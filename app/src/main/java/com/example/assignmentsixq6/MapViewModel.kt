package com.example.assignmentsixq6

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Data class to hold the entire state for the map screen.
data class MapState(
    val trailPolyline: List<LatLng> = emptyList(), // Points for the trail
    val parkPolygon: List<LatLng> = emptyList(),   // Points for the park area
    val polylineColor: Color = Color.Blue,         // Current color of the polyline
    val polylineWidth: Float = 10f,                // Current width of the polyline
    val polygonColor: Color = Color.Red,           // Current border color of the polygon
    val polygonWidth: Float = 5f,                  // Current border width of the polygon
    val polygonFillColor: Color = Color.Red.copy(alpha = 0.3f), // Current fill color of the polygon
    val clickedShapeInfo: String? = null           // Info to show when a shape is clicked
)

// ViewModel to manage and expose the state of the map.
class MapViewModel : ViewModel() {

    // Private, mutable state flow that holds the current UI state.
    private val _uiState = MutableStateFlow(MapState())
    // Public, read-only state flow for the UI to observe.
    val uiState = _uiState.asStateFlow()

    init {
        // Initialize the map with some sample polyline and polygon data.
        _uiState.value = _uiState.value.copy(
            trailPolyline = listOf(
                LatLng(34.0522, -118.2437), // Los Angeles
                LatLng(34.1526, -118.0762), // Monrovia Peak
                LatLng(34.2242, -117.9223)  // Mount Wilson
            ),
            parkPolygon = listOf(
                LatLng(34.08, -118.30),
                LatLng(34.09, -118.28),
                LatLng(34.07, -118.27),
                LatLng(34.06, -118.29)
            )
        )
    }

    // Updates the polyline color in the state.
    fun setPolylineColor(color: Color) {
        _uiState.update { it.copy(polylineColor = color) }
    }

    // Updates the polyline width in the state.
    fun setPolylineWidth(width: Float) {
        _uiState.update { it.copy(polylineWidth = width) }
    }

    // Updates the polygon's stroke and fill colors in the state.
    fun setPolygonColor(color: Color) {
        _uiState.update { it.copy(polygonColor = color, polygonFillColor = color.copy(alpha = 0.3f)) }
    }

    // Updates the polygon's stroke width in the state.
    fun setPolygonWidth(width: Float) {
        _uiState.update { it.copy(polygonWidth = width) }
    }

    // Sets the info text when the polyline is clicked.
    fun onPolylineClick() {
        _uiState.update { it.copy(clickedShapeInfo = "This is a hiking trail.") }
    }

    // Sets the info text when the polygon is clicked.
    fun onPolygonClick() {
        _uiState.update { it.copy(clickedShapeInfo = "This is a park area.") }
    }

    // Clears the info text.
    fun dismissInfo() {
        _uiState.update { it.copy(clickedShapeInfo = null) }
    }
}
