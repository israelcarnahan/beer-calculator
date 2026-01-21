package com.beercalculator

import org.junit.Assert.assertEquals
import org.junit.Test

class BeerConverterTest {
  @Test
  fun periodMultiplierMatchesSpec() {
    assertEquals(1.0, Period.Standard.multiplier, 0.0)
    assertEquals(52.0, Period.WeeklyYear.multiplier, 0.0)
    assertEquals(12.0, Period.MonthlyYear.multiplier, 0.0)
  }

  @Test
  fun convertsLitresToHectolitres() {
    val value = BeerConverter.convert(100.0, "Litre (L)", "Hectolitre (hL)", Period.Standard)
    assertEquals(1.0, value, 1e-10)
  }

  @Test
  fun formatsSmallAndLargeNumbers() {
    assertEquals("12,345.68", formatNumberSmart(12345.678))
    assertEquals("0.005", formatNumberSmart(0.005))
    assertEquals("0.0000345", formatNumberSmart(0.0000345))
  }
}
