import Foundation
public enum Period: String, CaseIterable, Identifiable { case standard="Standard (no yearly scaling)", perWeek="Per Week -> Year", perMonth="Per Month -> Year"; public var id:String{rawValue} }
public struct BeerConverter {
  public static let constants:[String:Double]=[
    "Brewers Barrel (BB)":163.659157,"Hectolitre (hL)":100.0,"Litre (L)":1.0,"Millilitre (mL)":0.001,
    "Gallon (imp)":163.659157/36.0,"Pint (imp)":163.659157/288.0,"50L Keg":50.0,"30L Keg":30.0,"19.5L Keg":19.5,
    "Case 24 x 330mL":24.0*0.33,"Case 15 x 500mL":15.0*0.5,"Case 12 x 330mL":12.0*0.33,"Case 24 x 355mL":24.0*0.355,"Case 24 x 250mL":24.0*0.25 ]
  public static func mult(_ p:Period)->Double{ switch p{case .perWeek: return 52; case .perMonth: return 12; default: return 1} }
  public static func convert(amount:Double, source:String, target:String, period:Period=.standard)->Double{
    guard let ls=constants[source], let lt=constants[target] else { return .nan }
    return amount * (ls/lt) * mult(period)
  }
}