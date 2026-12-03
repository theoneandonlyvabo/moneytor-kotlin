package id.vano.moneytor

import org.junit.Assert.assertEquals
import org.junit.Test

class M0SmokeTest {

    @Test
    fun `rupiah integer addition is exact`() {
        val coffeeIdr = 25_000L
        val lunchIdr = 45_000L

        assertEquals(70_000L, coffeeIdr + lunchIdr)
    }
}
