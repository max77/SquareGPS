package com.max77.skeleton.feature.tracker_list.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.max77.skeleton.coreui.theme.AndroidSkeletonTheme
import kotlin.random.Random

@Composable
fun TrackerListScreen(viewModel: TrackerListViewModel) =
    TrackerListScreen {
        viewModel.onTrackerClicked(Random.nextInt(100).toString())
    }

@Composable
private fun TrackerListScreen(onTrackerClicked: () -> Unit = {}) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = onTrackerClicked) {
            Text("Click me")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrackerListScreenPreview() {
    AndroidSkeletonTheme {
        TrackerListScreen()
    }
}
