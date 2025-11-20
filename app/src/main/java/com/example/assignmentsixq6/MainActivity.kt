package com.example.assignmentsixq6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.assignmentsixq6.ui.theme.AssignmentSixQ6Theme
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState

// Main entry point of the application.
class MainActivity : ComponentActivity() {
    // Lazily initializes the MapViewModel.
    private val mapViewModel: MapViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AssignmentSixQ6Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    // Set up the main screen composable.
                    MapScreen(viewModel = mapViewModel)
                }
            }
        }
    }
}

// Composable function for the main map screen.
@Composable
fun MapScreen(viewModel: MapViewModel) {
    // Collect the UI state from the ViewModel as a Compose state.
    val uiState by viewModel.uiState.collectAsState()

    // Manages the map's camera position and zoom.
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(34.1, -118.1), 10f)
    }

    // Box layout allows stacking composables (map, controls, info card).
    Box(Modifier.fillMaxSize()) {
        // The main Google Map composable.
        GoogleMap(
            modifier = Modifier.matchParentSize(),
            cameraPositionState = cameraPositionState
        ) {
            // Draws the hiking trail on the map.
            Polyline(
                points = uiState.trailPolyline,
                color = uiState.polylineColor,
                width = uiState.polylineWidth,
                clickable = true,
                onClick = {viewModel.onPolylineClick()} // Handle clicks
            )

            // Draws the park area on the map.
            Polygon(
                points = uiState.parkPolygon,
                strokeColor = uiState.polygonColor,
                strokeWidth = uiState.polygonWidth, // Use polygon width from state
                fillColor = uiState.polygonFillColor,
                clickable = true,
                onClick = {viewModel.onPolygonClick()} // Handle clicks
            )
        }
        // Column for UI controls, aligned to the bottom.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // UI for changing map properties.
            MapControls(viewModel = viewModel)
            // Show the info card only if there is info to display.
            uiState.clickedShapeInfo?.let { info ->
                InfoCard(info = info, onDismiss = viewModel::dismissInfo)
            }
        }
    }
}

// Composable for the customization controls (colors, width).
@Composable
fun MapControls(viewModel: MapViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    Card(modifier = Modifier.padding(bottom = 16.dp)) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            // --- Polyline Customization ---
            Text("Polyline Customization", style = MaterialTheme.typography.titleMedium)
            // Polyline width slider.
            Slider(
                value = uiState.polylineWidth,
                onValueChange = viewModel::setPolylineWidth,
                valueRange = 5f..25f
            )
            // Polyline color buttons.
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { viewModel.setPolylineColor(Color.Red) }) { Text("Red") }
                Button(onClick = { viewModel.setPolylineColor(Color.Green) }) { Text("Green") }
                Button(onClick = { viewModel.setPolylineColor(Color.Blue) }) { Text("Blue") }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // --- Polygon Customization ---
            Text("Polygon Customization", style = MaterialTheme.typography.titleMedium)
            // Polygon width slider.
            Slider(
                value = uiState.polygonWidth,
                onValueChange = viewModel::setPolygonWidth,
                valueRange = 5f..25f
            )
            // Polygon color buttons.
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { viewModel.setPolygonColor(Color.Red) }) { Text("Red") }
                Button(onClick = { viewModel.setPolygonColor(Color.Green) }) { Text("Green") }
                Button(onClick = { viewModel.setPolygonColor(Color.Blue) }) { Text("Blue") }
            }
        }
    }
}

// Composable for the information card that appears on click.
@Composable
fun InfoCard(info: String, onDismiss: () -> Unit) {
    Card {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = info, modifier = Modifier.padding(bottom = 8.dp))
            // Button to close the info card.
            Button(onClick = onDismiss) {
                Text("Dismiss")
            }
        }
    }
}
