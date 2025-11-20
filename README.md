# Assignment Six – Q6: Polyline & Polygon Map Overlays

## Overview
**Polyline & Polygon** is an Android app that visualizes custom map overlays using **Google Maps**.  
The app draws a **polyline** representing a hiking trail and a **polygon** highlighting a park or area of interest.  
Users can customize overlay appearance and tap overlays to view additional information.

---

## Features
- 🗺️ **Google Maps Integration**
  - Displays an interactive map centered on a default location
  - Renders a **polyline** (e.g., hiking trail)
  - Renders a **polygon** (e.g., park boundary or highlighted region)

- 🎨 **Customizable Overlays**
  - Change the **color** and **width** of both the polyline and polygon
  - UI controls update the overlays in real-time

- 👆 **Interactive Click Listeners**
  - Tap the polyline to show trail information
  - Tap the polygon to display area/park details

- 📍 **Clean Compose Integration**
  - Uses Maps Compose for rendering and overlay interaction
  - Smooth state updates using ViewModel and reactive state

---

## How to Run
```bash
git clone https://github.com/cangokmen/CS501-AssignmentSixQ6
# Open in Android Studio

# IMPORTANT: Add your Google Maps API key
# In your local.properties file, add:
MAPS_API_KEY=YOUR_API_KEY_HERE

# Sync the project, then run on an emulator or device
```

## How to Use

1. **Launch the app** and allow the map to load.
2. View the:
   - **Polyline** representing the hiking trail  
   - **Polygon** highlighting the park or area  
3. Tap the **polyline** to see trail details.
4. Tap the **polygon** to view information about the highlighted area.
5. Use the customization controls to adjust:
   - Polyline **color & width**  
   - Polygon **color & width**  
6. Experiment with overlay styles to personalize your map view.
