import SwiftUI
struct ContentView: View {
  @State private var period:Period=.standard; @State private var amount:String="10"; @State private var source:String="50L Keg"; @State private var target:String="Brewers Barrel (BB)"
  private let units=BeerConverter.constants.keys.sorted()
  private let quick=["Hectolitre (hL)","Litre (L)","Pint (imp)","Gallon (imp)","Brewers Barrel (BB)","50L Keg","30L Keg","19.5L Keg","Case 24 x 330mL","Case 15 x 500mL"]
  var body: some View {
    VStack(spacing:16){
      Text(result()).font(.system(size:40,weight:.semibold,design:.rounded)).frame(maxWidth:.infinity,alignment:.trailing).padding().background(Color(.secondarySystemBackground)).cornerRadius(12)
      HStack{
        Picker("Period", selection:$period){ ForEach(Period.allCases){ Text($0.rawValue).tag($0) } }.pickerStyle(.menu)
        TextField("Amount", text:$amount).keyboardType(.decimalPad).textFieldStyle(.roundedBorder)
      }
      HStack{
        Picker("Source", selection:$source){ ForEach(units, id:\.self){ Text($0).tag($0)} }.pickerStyle(.menu)
        Picker("Target", selection:$target){ ForEach(units, id:\.self){ Text($0).tag($0)} }.pickerStyle(.menu)
      }
      List(quick, id:\.self){ tgt in HStack{ Text(tgt); Spacer(); Text(fmt(BeerConverter.convert(amount: Double(amount) ?? .nan, source: source, target: tgt, period: period))) } }
    }.padding()
  }
  func result()->String { fmt(BeerConverter.convert(amount: Double(amount) ?? .nan, source: source, target: target, period: period)) }
  func fmt(_ v:Double)->String{ if v.isNaN || v.isInfinite { return "–" }; let nf=NumberFormatter(); nf.maximumFractionDigits=3; return nf.string(from: NSNumber(value:v)) ?? "–" }
}