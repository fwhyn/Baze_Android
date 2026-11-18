package com.fwhyn.app.deandro.feature.presentation.learncompose

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun ItemVsItemsLazyColumn() {
    LazyColumn() {
        item {
            Text(
                text = " This is Header",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items(20) {
            Text(
                text = " This is Item $it",
                style = MaterialTheme.typography.bodyLarge
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = " This is Footer",
                style = MaterialTheme.typography.headlineSmall
            )
        }

    }
}