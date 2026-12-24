package pl.powernap.studio

import android.app.AlarmManager
import android.content.Intent
import android.media.AudioManager
import android.os.Looper
import android.os.Vibrator
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowAlarmManager
import java.time.Duration

/** Calls and other apps take audio focus. The nap may go quiet, the wake-up may not. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class NapServiceTest {
    private val context get() = RuntimeEnvironment.getApplication()
    private val store get() = Store(context)
    private val audioManager get() = shadowOf(context.getSystemService(AudioManager::class.java))
    private val service = Robolectric.buildService(NapService::class.java)
    /** When the phone will wake the user, or null when no alarm is set. */
    private val alarm get() = context.getSystemService(AlarmManager::class.java).nextAlarmClock?.triggerTime

    @Before fun setUp() {
        ShadowAlarmManager.setCanScheduleExactAlarms(true)
        service.create()
    }
    @After fun tearDown() { service.destroy() }

    private fun send(action: String) { service.withIntent(Intent(context,NapService::class.java).setAction(action)).startCommand(0,1) }
    private fun pass(time: Duration) = shadowOf(Looper.getMainLooper()).idleFor(time)
    private fun focus(change: Int) {
        audioManager.lastAudioFocusRequest.listener.onAudioFocusChange(change)
        pass(Duration.ofSeconds(1))
    }
    /** Does what AlarmReceiver does. The app reads the real clock, so the end of the nap moves instead of the time. */
    private fun timeUp() {
        store.session = store.session.copy(end=System.currentTimeMillis())
        send("WAKE")
        pass(Duration.ofSeconds(1))
    }
    private fun startNap(): Long {
        send("START")
        pass(Duration.ofSeconds(1))
        assertEquals(Phase.NAPPING,store.session.phase)
        assertEquals(store.session.end,alarm)
        return store.session.end
    }

    @Test fun callMutesTheNapAndKeepsTheAlarm() {
        val end=startNap()
        focus(AudioManager.AUDIOFOCUS_LOSS_TRANSIENT)
        assertEquals(Phase.NAPPING,store.session.phase)
        assertEquals(end,store.session.end)
        assertEquals(end,alarm)
        assertEquals(0f,service.get().audio.volume)
        focus(AudioManager.AUDIOFOCUS_GAIN)
        assertEquals(end,alarm)
        assertTrue(service.get().audio.volume>0f)
    }
    @Test fun anotherPlayerMutesTheNapAndTheAlarmStillRings() {
        startNap()
        focus(AudioManager.AUDIOFOCUS_LOSS)
        assertNotNull(alarm)
        timeUp()
        assertEquals(Phase.WAKING,store.session.phase)
        assertEquals(store.alarmVolume,service.get().audio.volume)
    }
    @Test fun alarmRingsWhenFocusIsRefused() {
        startNap()
        audioManager.setNextFocusRequestResponse(AudioManager.AUDIOFOCUS_REQUEST_FAILED)
        timeUp()
        assertEquals(Phase.WAKING,store.session.phase)
        assertEquals(store.alarmVolume,service.get().audio.volume)
        assertTrue(shadowOf(context.getSystemService(Vibrator::class.java)).isVibrating)
    }
    @Test fun nothingSilencesARingingAlarm() {
        startNap()
        timeUp()
        listOf(AudioManager.AUDIOFOCUS_LOSS_TRANSIENT,AudioManager.AUDIOFOCUS_LOSS).forEach {
            focus(it)
            assertEquals(Phase.WAKING,store.session.phase)
            assertEquals(store.alarmVolume,service.get().audio.volume)
            assertTrue(shadowOf(context.getSystemService(Vibrator::class.java)).isVibrating)
        }
    }
    @Test fun snoozeDuringACallStillWakes() {
        startNap()
        audioManager.setNextFocusRequestResponse(AudioManager.AUDIOFOCUS_REQUEST_FAILED)
        timeUp()
        send("SNOOZE")
        assertEquals(Phase.NAPPING,store.session.phase)
        assertEquals(store.session.end,alarm)
        timeUp()
        assertEquals(Phase.WAKING,store.session.phase)
    }
    @Test fun manualPauseStillCancelsTheAlarmUntilResumed() {
        startNap()
        send("PAUSE")
        assertEquals(Phase.PAUSED,store.session.phase)
        assertNull(alarm)
        send("START")
        assertEquals(Phase.NAPPING,store.session.phase)
        assertEquals(store.session.end,alarm)
    }
}
