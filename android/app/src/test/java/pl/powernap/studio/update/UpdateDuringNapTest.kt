package pl.powernap.studio.update

import android.content.ContextWrapper
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.Signature
import android.os.Looper
import org.json.JSONArray
import org.json.JSONObject
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import pl.powernap.studio.update.AppUpdater.Phase
import pl.powernap.studio.update.AppUpdater.Problem
import java.io.File
import java.util.concurrent.CountDownLatch
import java.util.concurrent.ExecutorService
import java.util.concurrent.TimeUnit

/** Installing an update closes the app, so it has to wait until the nap is over. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class UpdateDuringNapTest {
    private val context get() = RuntimeEnvironment.getApplication()
    private val state get() = AppUpdater.state()

    /** The app has found version 99.0.0, and the file it is going to download is a good one. */
    @Before fun setUp() {
        // The updater lives as long as the process does, so what the previous test left behind goes first.
        updater("state").set(null, AppUpdater.State(Phase.IDLE, null, emptyList(), -1, null))
        val packages = shadowOf(context.packageManager)
        packages.getInternalMutablePackageInfo(context.packageName).signatures = arrayOf(Signature("0a"))
        packages.setPackageArchiveInfo(File(context.cacheDir, "app-update.apk").path, PackageInfo().apply {
            packageName = context.packageName
            longVersionCode = 99
            signatures = arrayOf(Signature("0a"))
        })
        context.applicationInfo.flags = context.applicationInfo.flags or ApplicationInfo.FLAG_DEBUGGABLE
        val folder = File(context.filesDir, "update-test").apply { mkdirs() }
        File(folder, "new.apk").writeText("new version")
        val file = JSONObject().put("name", "new.apk").put("size", 11)
            .put("browser_download_url", "https://github.com/${AppUpdater.REPO}/releases/download/v99.0.0/new.apk")
        File(folder, "releases.json").writeText(JSONArray().put(JSONObject().put("tag_name", "v99.0.0")
            .put("published_at", "2026-12-24T12:00:00Z").put("body", "- A change").put("assets", JSONArray().put(file))).toString())
        AppUpdater.setBusy(false)
        AppUpdater.check(context)
        settle()
        assertEquals(Phase.AVAILABLE, state.phase)
    }
    @After fun tearDown() { AppUpdater.setBusy(false) }

    private fun updater(field: String) = AppUpdater::class.java.getDeclaredField(field).apply { isAccessible = true }

    /** Lets the updater finish its work in the background and show the result. */
    private fun settle() {
        (updater("WORKER").get(null) as ExecutorService).submit {}.get(20, TimeUnit.SECONDS)
        shadowOf(Looper.getMainLooper()).idle()
    }

    /** Presses "Update" and does something before the whole file has arrived. */
    private fun update(meanwhile: () -> Unit) {
        val rest = CountDownLatch(1)
        AppUpdater.update(object : ContextWrapper(context) {
            override fun getApplicationContext() = this
            override fun getCacheDir(): File { rest.await(); return super.getCacheDir() }
        })
        assertEquals(Phase.DOWNLOADING, state.phase)
        meanwhile()
        rest.countDown()
        settle()
    }

    @Test fun `an update downloaded without a nap goes on to the installation`() {
        update {}
        assertEquals(1, context.packageManager.packageInstaller.mySessions.size)
    }

    @Test fun `a nap started during the download is not interrupted`() {
        update { AppUpdater.setBusy(true) }
        assertEquals(Problem.BUSY, state.problem)
        assertTrue(context.packageManager.packageInstaller.mySessions.isEmpty())
        AppUpdater.setBusy(false)
        assertEquals("the offer comes back after the nap", Phase.AVAILABLE, state.phase)
    }

    @Test fun `the update button says why it does nothing during a nap`() {
        AppUpdater.setBusy(true)
        AppUpdater.update(context)
        assertEquals(Problem.BUSY, state.problem)
        assertFalse(AppUpdater.offerDue(context))
        AppUpdater.setBusy(false)
        assertEquals(Phase.AVAILABLE, state.phase)
        assertTrue(AppUpdater.offerDue(context))
    }
}
