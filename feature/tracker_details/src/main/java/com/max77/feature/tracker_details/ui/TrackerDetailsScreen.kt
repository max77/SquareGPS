package com.max77.feature.tracker_details.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.max77.skeleton.coreui.appscreen.AppScreen
import com.max77.skeleton.coreui.theme.AndroidSkeletonTheme
import com.max77.skeleton.coreui.viewstate.ViewState

@Composable
fun TrackerDetailsScreen(viewModel: TrackerDetailsViewModel) {
    val viewState by viewModel.state.collectAsStateWithLifecycle()
    TrackerDetailsScreen(viewState)
}

@Composable
private fun TrackerDetailsScreen(viewState: TrackerDetailsViewState) {
    AppScreen(viewState) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(it)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrackerDetailsScreenPreview() {
    AndroidSkeletonTheme {
        TrackerDetailsScreen(ViewState.Success("12345"))
    }
}
