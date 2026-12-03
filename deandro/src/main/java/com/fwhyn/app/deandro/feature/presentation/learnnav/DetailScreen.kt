package com.fwhyn.app.deandro.feature.presentation.learnnav

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(
    productId: Int,
    onBack: () -> Unit,
) {
    val product = products.find { it.id == productId }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Produk: ${product?.name ?: "Tidak ditemukan"}")
        Button(
            onClick = onBack
        ) {
            Text("Kembali")
        }
    }
}