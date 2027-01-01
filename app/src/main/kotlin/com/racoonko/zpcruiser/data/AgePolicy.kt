package com.racoonko.zpcruiser.data

object AgePolicy {
    const val MIN_AGE = 21

    fun isOldEnough(age: Int): Boolean = age >= MIN_AGE
}
