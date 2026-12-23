package neth.iecal.curbox.blockers

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AppBlockerCoverInPlaceTest {

    @Test
    fun coversInPlaceForNormalUnlockableWarningWithoutShizuku() {
        assertTrue(
            AppBlocker.shouldCoverAppInPlace(
                isWarningDialogHidden = false,
                isProceedDisabled = false,
                isShizukuAvailable = false
            )
        )
    }

    @Test
    fun doesNotCoverInPlaceWhenWarningDialogIsHidden() {
        assertFalse(
            AppBlocker.shouldCoverAppInPlace(
                isWarningDialogHidden = true,
                isProceedDisabled = false,
                isShizukuAvailable = false
            )
        )
    }

    @Test
    fun doesNotCoverInPlaceWhenProceedIsDisabled() {
        assertFalse(
            AppBlocker.shouldCoverAppInPlace(
                isWarningDialogHidden = false,
                isProceedDisabled = true,
                isShizukuAvailable = false
            )
        )
    }

    @Test
    fun doesNotCoverInPlaceWhenShizukuIsAvailable() {
        assertFalse(
            AppBlocker.shouldCoverAppInPlace(
                isWarningDialogHidden = false,
                isProceedDisabled = false,
                isShizukuAvailable = true
            )
        )
    }
}
