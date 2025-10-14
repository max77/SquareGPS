package com.max77.skeleton.feature.tracker_list.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.max77.skeleton.coreui.appscreen.AppScreen
import com.max77.skeleton.coreui.theme.AndroidSkeletonTheme
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.feature.tracker_list.model.TrackerViewData
import com.max77.skeleton.feature.tracker_list.viewmodel.TrackerListViewModel

@Composable
fun TrackerListScreen(viewModel: TrackerListViewModel = viewModel()) {
    val viewState: ViewState<List<TrackerViewData>> by viewModel.viewState.collectAsState()

    AppScreen(viewState) { trackers ->
        TrackerListScreen(
            trackers = trackers,
            isRefreshing = viewState is ViewState.Loading,
            onRefresh = { viewModel.onRefresh() },
            onTrackerClicked = { trackerId -> viewModel.onTrackerClicked(trackerId) },
            onGoToMap = { viewModel.onGoToMap() }
        )
    }
}

@Composable
private fun TrackerListScreen(
    trackers: List<TrackerViewData>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onTrackerClicked: (String) -> Unit = {},
    onGoToMap: () -> Unit = {}
) {
    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = Modifier.padding(16.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                trackers.forEach { tracker ->
                    item {
                        TrackerListItem(tracker) {
                            onTrackerClicked(tracker.id)
                        }
                    }
                }
            }
            Button(onClick = onGoToMap, modifier = Modifier.height(48.dp)) {
                Text("Show on Map")
            }
        }
    }
}

@Composable
private fun TrackerListItem(
    tracker: TrackerViewData,
    onTrackerClicked: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = onTrackerClicked,
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Tracker ID: ${tracker.id}")
            Text(text = "Tracker Label: ${tracker.label}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrackerListScreenPreview() {
    AndroidSkeletonTheme {
        TrackerListScreen(
            trackers = listOf(
                TrackerViewData(id = "1", label = "Tracker 1", imageUrl = ""),
                TrackerViewData(id = "2", label = "Tracker 2", imageUrl = ""),
                TrackerViewData(id = "3", label = "Tracker 3", imageUrl = ""),
                TrackerViewData(id = "4", label = "Tracker 4", imageUrl = ""),
            ),
            isRefreshing = false,
            onRefresh = {},
            onTrackerClicked = {},
        )
    }
}
