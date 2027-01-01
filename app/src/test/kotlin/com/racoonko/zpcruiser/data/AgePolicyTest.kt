package com.racoonko.zpcruiser.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AgePolicyTest {
    @Test
    fun twentyIsRejected() {
        assertFalse(AgePolicy.isOldEnough(20))
    }

    @Test
    fun twentyOneIsAccepted() {
        assertTrue(AgePolicy.isOldEnough(21))
    }
}
