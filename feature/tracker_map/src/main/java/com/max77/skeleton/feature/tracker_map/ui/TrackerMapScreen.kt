package com.max77.skeleton.feature.tracker_map.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.max77.skeleton.coreui.appscreen.AppScreen
import com.max77.skeleton.coreui.viewstate.ViewState
import com.max77.skeleton.feature.tracker_map.R
import com.max77.skeleton.feature.tracker_map.model.TrackerMapViewData
import com.max77.skeleton.feature.tracker_map.viewmodel.TrackerMapViewModel

@Composable
fun TrackerMapScreen(viewModel: TrackerMapViewModel) {
    val viewState: ViewState<List<TrackerMapViewData>> by viewModel.viewState.collectAsState()
    val viewBounds by viewModel.viewBounds.collectAsState()

    val cameraPositionState = rememberCameraPositionState()
    var isMapLoaded by remember { mutableStateOf(false) }

    // When viewBounds changes for the first time, animate the camera to fit the new bounds with a 100-pixel margin.
    LaunchedEffect(viewBounds != null, isMapLoaded) {
        if (isMapLoaded) {
            viewBounds?.let {
                cameraPositionState.animate(
                    CameraUpdateFactory.newLatLngBounds(it, 100)
                )
            }
        }
    }

    AppScreen(viewState) { trackerData ->
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            onMapLoaded = {
                isMapLoaded = true
            }
        ) {
            val icon = bitmapDescriptorFromVector(R.drawable.ic_navigation_arrow)

            trackerData.forEach { tracker ->
                Marker(
                    state = MarkerState(position = tracker.latLng),
                    title = tracker.label,
                    snippet = "Speed: ${tracker.speed} km/h",
                    anchor = Offset(0.5f, 0.5f),
                    icon = icon,
                    rotation = tracker.headingDegrees
                )
            }
        }
    }
}
