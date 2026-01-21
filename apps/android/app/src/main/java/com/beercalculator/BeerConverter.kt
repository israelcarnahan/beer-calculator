package com.beercalculator

import java.util.Locale
import kotlin.math.abs

enum class Period(val label: String, val multiplier: Double) {
  Standard("Standard", 1.0),
  WeeklyYear("Weekly -> Year", 52.0),
  MonthlyYear("Monthly -> Year", 12.0)
}

data class ConversionResult(val unit: String, val value: Double)

object BeerConverter {
  val unitLitres: Map<String, Double> = mapOf(
    "Brewers Barrel (BB)" to 163.659157,
    "Hectolitre (hL)" to 100.0,
    "Litre (L)" to 1.0,
    "Millilitre (mL)" to 0.001,
    "Gallon (imp)" to 4.546087694444444,
    "Pint (imp)" to 0.5682609618055555,
    "50L Keg" to 50.0,
    "30L Keg" to 30.0,
    "19.5L Keg" to 19.5,
    "Case 24 x 330mL" to 7.92,
    "Case 15 x 500mL" to 7.5,
    "Case 12 x 330mL" to 3.96,
    "Case 24 x 355mL" to 8.52,
    "Case 24 x 250mL" to 6.0
  )

  val unitOrder: List<String> = listOf(
    "Brewers Barrel (BB)",
    "Hectolitre (hL)",
    "Gallon (imp)",
    "Litre (L)",
    "50L Keg",
    "30L Keg",
    "19.5L Keg",
    "Pint (imp)",
    "Case 24 x 330mL",
    "Case 15 x 500mL",
    "Millilitre (mL)",
    "Case 12 x 330mL",
    "Case 24 x 355mL",
    "Case 24 x 250mL"
  )

  fun convert(amount: Double, sourceUnit: String, targetUnit: String, period: Period): Double {
    if (!amount.isFinite()) return 0.0
    val sourceLitres = unitLitres[sourceUnit] ?: error("Unknown unit")
    val targetLitres = unitLitres[targetUnit] ?: error("Unknown unit")
    return amount * (sourceLitres / targetLitres) * period.multiplier
  }

  fun getAllConversions(amount: Double, sourceUnit: String, period: Period): List<ConversionResult> {
    return unitOrder.map { unit ->
      ConversionResult(unit, convert(amount, sourceUnit, unit, period))
    }
  }
}

fun formatNumberSmart(rawValue: Double?): String {
  val value = rawValue?.takeIf { it.isFinite() } ?: 0.0
  val absValue = abs(value)

  val maxDecimals = when {
    absValue >= 1000 -> 2
    absValue >= 100 -> 2
    absValue >= 1 -> 3
    absValue >= 0.01 -> 4
    absValue >= 0.0001 -> 6
    else -> 8
  }

  val fixed = String.format(Locale.US, "%.${maxDecimals}f", absValue)
  val trimmed = fixed.trimEnd('0').trimEnd('.')
  val parts = trimmed.split(".")
  val intPart = parts[0].replace(Regex("\\B(?=(\\d{3})+(?!\\d))"), ",")
  val sign = if (value < 0) "-" else ""

  return if (parts.size > 1) "$sign$intPart.${parts[1]}" else "$sign$intPart"
}
