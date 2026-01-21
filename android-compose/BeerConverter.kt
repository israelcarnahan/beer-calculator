package beer
object BeerConverter {
  @JvmStatic val constants=mapOf(
    "Brewers Barrel (BB)" to 163.659157, "Hectolitre (hL)" to 100.0, "Litre (L)" to 1.0, "Millilitre (mL)" to 0.001,
    "Gallon (imp)" to 163.659157/36.0, "Pint (imp)" to 163.659157/288.0, "50L Keg" to 50.0, "30L Keg" to 30.0, "19.5L Keg" to 19.5,
    "Case 24 x 330mL" to 24.0*0.33, "Case 15 x 500mL" to 15.0*0.5, "Case 12 x 330mL" to 12.0*0.33, "Case 24 x 355mL" to 24.0*0.355, "Case 24 x 250mL" to 24.0*0.25 )
  @JvmStatic fun mult(p:String)= when(p){ "Per Week -> Year"->52.0; "Per Month -> Year"->12.0; else->1.0 }
  @JvmStatic fun convert(amount:Double, source:String, target:String, period:String="Standard (no yearly scaling)"):Double{
    val ls=constants[source]?:return Double.NaN; val lt=constants[target]?:return Double.NaN; return amount * (ls/lt) * mult(period)
  }
}