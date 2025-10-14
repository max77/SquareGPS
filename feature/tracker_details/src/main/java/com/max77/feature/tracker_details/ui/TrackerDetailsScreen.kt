package com.max77.feature.tracker_details.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.max77.feature.tracker_details.model.TrackerDetailsViewData
import com.max77.feature.tracker_details.viewmodel.TrackerDetailsViewModel
import com.max77.skeleton.coreui.appscreen.AppScreen
import com.max77.skeleton.coreui.theme.AndroidSkeletonTheme
import com.max77.skeleton.coreui.viewstate.ViewState

@Composable
fun TrackerDetailsScreen(viewModel: TrackerDetailsViewModel = viewModel()) {
    val viewState: ViewState<TrackerDetailsViewData> by viewModel.viewState.collectAsState()

    AppScreen(viewState) { TrackerDetailsScreen(it) }
}

@Composable
private fun TrackerDetailsScreen(tracker: TrackerDetailsViewData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .border(1.dp, Color.Gray)
    ) {
        InfoRow("ID", tracker.id)
        InfoRow("Label", tracker.label)
        InfoRow("Model", tracker.model)
        InfoRow("Device ID", tracker.deviceId)
        tracker.phone?.let { InfoRow("Phone", it) }
        InfoRow("Blocked", tracker.blocked.toString())
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "$label:",
            modifier = Modifier
                .weight(0.3f)
                .border(1.dp, Color.LightGray)
                .padding(8.dp),
            fontSize = 16.sp
        )
        Text(
            text = value,
            modifier = Modifier
                .weight(0.7f)
                .border(1.dp, Color.LightGray)
                .padding(8.dp),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TrackerDetailsScreenPreview() {
    AndroidSkeletonTheme {
        TrackerDetailsScreen(
            tracker = TrackerDetailsViewData(
                id = "1",
                label = "Tracker 1",
                model = "Model X",
                deviceId = "12345",
                phone = "555-1234",
                blocked = false,
            )
        )
    }
}
