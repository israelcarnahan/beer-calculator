package com.beercalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.beercalculator.ui.theme.BeerCalculatorTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      BeerCalculatorTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
          BeerCalculatorScreen()
        }
      }
    }
  }
}

@Composable
fun BeerCalculatorScreen() {
  var period by remember { mutableStateOf(Period.Standard) }
  var amountInput by remember { mutableStateOf("0") }
  var sourceUnit by remember { mutableStateOf("50L Keg") }
  var targetUnit by remember { mutableStateOf("Brewers Barrel (BB)") }
  var isExpanded by remember { mutableStateOf(true) }

  val amount = amountInput.toDoubleOrNull()?.takeIf { it >= 0 } ?: 0.0
  val primaryValue = BeerConverter.convert(amount, sourceUnit, targetUnit, period)
  val conversions = BeerConverter.getAllConversions(amount, sourceUnit, period)

  Column(
    modifier = Modifier
      .fillMaxSize()
      .padding(horizontal = 20.dp, vertical = 24.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp)
  ) {
    Surface(
      tonalElevation = 2.dp,
      shape = RoundedCornerShape(24.dp),
      modifier = Modifier.fillMaxWidth()
    ) {
      Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.End
      ) {
        Text(
          text = formatNumberSmart(primaryValue),
          fontSize = 36.sp,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.primary
        )
        Text(
          text = targetUnit,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }
    }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
      DropdownField(
        label = "Period",
        options = Period.values().map { it.label },
        selected = period.label,
        onSelected = { selected ->
          period = Period.values().first { it.label == selected }
        }
      )

      OutlinedTextField(
        value = amountInput,
        onValueChange = { amountInput = it },
        label = { Text("Amount") },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true
      )

      DropdownField(
        label = "Source Unit",
        options = BeerConverter.unitOrder,
        selected = sourceUnit,
        onSelected = { sourceUnit = it }
      )

      DropdownField(
        label = "Target Unit",
        options = BeerConverter.unitOrder,
        selected = targetUnit,
        onSelected = { targetUnit = it }
      )
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
      TextButton(
        onClick = { isExpanded = !isExpanded },
        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.onSurface),
        modifier = Modifier.fillMaxWidth()
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Text(text = "All Conversions", fontWeight = FontWeight.SemiBold)
          val icon = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown
          androidx.compose.material3.Icon(imageVector = icon, contentDescription = null)
        }
      }

      if (isExpanded) {
        LazyColumn(
          verticalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.fillMaxWidth()
        ) {
          items(conversions) { item ->
            val isTarget = item.unit == targetUnit
            Surface(
              shape = RoundedCornerShape(18.dp),
              border = if (isTarget) BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
              else BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
              color = if (isTarget) MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
              else MaterialTheme.colorScheme.surface,
              modifier = Modifier.fillMaxWidth()
            ) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(text = item.unit, fontWeight = FontWeight.SemiBold)
                Text(text = formatNumberSmart(item.value), fontWeight = FontWeight.SemiBold)
              }
            }
          }
          item { Spacer(modifier = Modifier.height(6.dp)) }
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
  label: String,
  options: List<String>,
  selected: String,
  onSelected: (String) -> Unit
) {
  var expanded by remember { mutableStateOf(false) }

  ExposedDropdownMenuBox(
    expanded = expanded,
    onExpandedChange = { expanded = !expanded },
    modifier = Modifier.fillMaxWidth()
  ) {
    OutlinedTextField(
      readOnly = true,
      value = selected,
      onValueChange = {},
      label = { Text(label) },
      trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
      modifier = Modifier
        .menuAnchor()
        .fillMaxWidth()
    )
    ExposedDropdownMenu(
      expanded = expanded,
      onDismissRequest = { expanded = false }
    ) {
      options.forEach { option ->
        DropdownMenuItem(
          text = { Text(option) },
          onClick = {
            onSelected(option)
            expanded = false
          }
        )
      }
    }
  }
}
