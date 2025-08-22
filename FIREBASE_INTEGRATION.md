# Firebase Remote Config Integration

This document explains how Firebase Remote Config is integrated into the control screen to load dynamic data.

## Overview

The control screen now fetches data from Firebase Remote Config instead of using hardcoded dummy data. The integration includes:

1. **Firebase Remote Config Service** - Handles fetching and parsing data
2. **Data Models** - Represents the control data structure
3. **ViewModel** - Manages UI state and data loading
4. **Updated UI Components** - Support both local and remote images

## Data Structure

The Firebase Remote Config expects the following structure:

### Config Parameters:
- `config/storage_url` - Base URL for assets (e.g., "https://cdn.aivory.app/theme/")
- `master-data/control_centers` - JSON array of control data

### Control Data Format:
```json
[
  {
    "id": "1",
    "banner": "control/1/banner.webp",
    "background": "control/1/bg.webp",
    "folderUrl": "control/1"
  },
  {
    "id": "2",
    "banner": "control/2/banner.webp",
    "background": "control/2/bg.webp",
    "folderUrl": "control/2"
  }
]
```

## Implementation Details

### 1. RemoteConfigService
- Fetches data from Firebase Remote Config
- Parses JSON using Gson
- Handles errors gracefully
- Caches data for 1 hour

### 2. Data Models
- `ControlData` - Represents individual control items
- `ConfigData` - Represents the complete configuration

### 3. ControlViewModel
- Manages UI state (loading, error, data)
- Fetches data on initialization
- Provides retry functionality
- Maps Firebase data to UI models

### 4. Updated ImageGridItem
- Supports both local resources and remote URLs
- Uses Coil for image loading
- Backward compatible with existing local images

## Usage

The control screen automatically loads data from Firebase Remote Config when the app starts. The UI shows:

- **Loading state** - Circular progress indicator
- **Error state** - Error message with retry button
- **Success state** - Grid of control items with remote images

## Dependencies Added

- `com.google.firebase:firebase-config` - Firebase Remote Config
- `com.google.code.gson:gson:2.10.1` - JSON parsing
- `coil.compose:coil-compose:2.5.0` - Image loading (already present)

## Example Remote Config Setup

In Firebase Console:

1. Go to Remote Config
2. Add parameter `config/storage_url` with value `https://cdn.aivory.app/theme/`
3. Add parameter `master-data/control_centers` with JSON array of control data
4. Publish changes

## Testing

To test the integration:

1. Ensure Firebase project is properly configured
2. Add test data to Remote Config
3. Run the app and navigate to Control screen
4. Verify images load from remote URLs
5. Check error handling by temporarily removing parameters

## Error Handling

The implementation includes comprehensive error handling:

- Network errors
- JSON parsing errors
- Missing parameters
- Invalid data structure

All errors are displayed to the user with retry functionality.


