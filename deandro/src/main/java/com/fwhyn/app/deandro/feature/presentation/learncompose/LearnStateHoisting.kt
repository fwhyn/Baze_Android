package com.fwhyn.app.deandro.feature.presentation.learncompose

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun LearnStateHoisting(
    count: Int,
    onIncrement: () -> Unit,
) {

    Button(
        onClick = onIncrement
    ) {
        Text(text = "Count: $count")
    }
}

@Preview
@Composable
fun LearnStateHoistingPreview() {

    var count by remember {
        mutableIntStateOf(0)
    }

    Column {
        LearnStateHoisting(
            count = count,
            onIncrement = {
                count++
            }
        )

        Text(text = "Count: $count")
    }
}