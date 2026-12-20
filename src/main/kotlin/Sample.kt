package dev.jen.sample69
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

fun adjust(value: Int, delta: Int) = (value.toLong()+delta).coerceIn(0L,20L).toInt()

@Composable fun Quantity(value:Int, onChange:(Int)->Unit) {
    require(value in 0..20)
    Row {
        Button(onClick = { onChange(adjust(value,-1)) },enabled=value>0) { Text("Remove") }
        Text("Quantity: $value")
        Button(onClick = { onChange(adjust(value,1)) },enabled=value<20) { Text("Add") }
    }
}
