package beer.app
import android.os.Bundle
import androidx.activity.ComponentActivity; import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*; import androidx.compose.foundation.lazy.LazyColumn; import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*; import androidx.compose.runtime.*; import androidx.compose.ui.Modifier; import androidx.compose.ui.text.font.FontWeight; import androidx.compose.ui.unit.dp; import androidx.compose.ui.unit.sp
import beer.BeerConverter
class MainActivity: ComponentActivity(){ override fun onCreate(savedInstanceState: Bundle?){ super.onCreate(savedInstanceState); setContent{ App() } } }
@OptIn(ExperimentalMaterial3Api::class) @Composable fun App(){
  val periods=listOf("Standard (no yearly scaling)","Per Week -> Year","Per Month -> Year"); val units=BeerConverter.constants.keys.sorted()
  var period by remember{ mutableStateOf(periods.first()) }; var amount by remember{ mutableStateOf("10") }
  var source by remember{ mutableStateOf("50L Keg") }; var target by remember{ mutableStateOf("Brewers Barrel (BB)") }
  val quick=listOf("Hectolitre (hL)","Litre (L)","Pint (imp)","Gallon (imp)","Brewers Barrel (BB)","50L Keg","30L Keg","19.5L Keg","Case 24 x 330mL","Case 15 x 500mL")
  Scaffold{ pad-> Column(Modifier.padding(pad).padding(16.dp), verticalArrangement=Arrangement.spacedBy(12.dp)){
    Text(text=fmt(BeerConverter.convert(amount.toDoubleOrNull()?:Double.NaN, source, target, period)), fontSize=36.sp, fontWeight=FontWeight.SemiBold, modifier=Modifier.fillMaxWidth())
    Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.spacedBy(12.dp)){
      Dropdown(label="Period", options=periods, selection=period){ period=it }
      OutlinedTextField(value=amount, onValueChange={amount=it}, label={Text("Amount")}, modifier=Modifier.weight(1f))
    }
    Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.spacedBy(12.dp)){
      Dropdown(label="Source", options=units, selection=source){ source=it }
      Dropdown(label="Target", options=units, selection=target){ target=it }
    }
    LazyColumn(verticalArrangement=Arrangement.spacedBy(6.dp)){
      items(quick){ tgt-> Row(Modifier.fillMaxWidth(), horizontalArrangement=Arrangement.SpaceBetween){ Text(tgt); Text(fmt(BeerConverter.convert(amount.toDoubleOrNull()?:Double.NaN, source, tgt, period))) } }
    }
  } }
}
@OptIn(ExperimentalMaterial3Api::class) @Composable fun Dropdown(label:String, options:List<String>, selection:String, onSelect:(String)->Unit){
  var expanded by remember{ mutableStateOf(false) }
  ExposedDropdownMenuBox(expanded=expanded, onExpandedChange={ expanded=!expanded }){
    OutlinedTextField(value=selection, onValueChange={}, readOnly=true, label={ Text(label) }, trailingIcon={ ExposedDropdownMenuDefaults.TrailingIcon(expanded) }, modifier=Modifier.menuAnchor().weight(1f))
    ExposedDropdownMenu(expanded=expanded, onDismissRequest={ expanded=false }){ options.forEach{ opt-> DropdownMenuItem(text={ Text(opt) }, onClick={ onSelect(opt); expanded=false }) } }
  }
}
fun fmt(v:Double)= if (v.isNaN() || v.isInfinite()) "–" else "%,.3f".format(v)