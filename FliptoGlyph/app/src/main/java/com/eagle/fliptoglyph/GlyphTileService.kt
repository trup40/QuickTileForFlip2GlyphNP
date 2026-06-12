package com.eagle.fliptoglyph

import android.database.ContentObserver
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService

class GlyphTileService : TileService() {

    // Note: The typo 'ebable' is strictly required as it is hardcoded in the Nothing OS system framework.
    // Really NP? WTF :)
    private val SETTING_KEY = "led_effect_gestures_flip_ebable"
    private lateinit var observer: SettingsObserver

    override fun onCreate() {
        super.onCreate()
        // Initialize the observer to run on the main thread
        observer = SettingsObserver(Handler(Looper.getMainLooper()))
    }

    override fun onStartListening() {
        super.onStartListening()
        // Start listening for changes to the specific setting to keep the tile synced
        contentResolver.registerContentObserver(
            Settings.Global.getUriFor(SETTING_KEY), false, observer
        )
        updateTileState()
    }

    override fun onStopListening() {
        super.onStopListening()
        // Stop listening to save battery when the Quick Settings panel is closed
        contentResolver.unregisterContentObserver(observer)
    }

    override fun onClick() {
        super.onClick()
        // Get the current system state
        val currentState = Settings.Global.getInt(contentResolver, SETTING_KEY, 0)

        // Toggle the state (if 1 make it 0, if 0 make it 1)
        val newState = if (currentState == 1) 0 else 1

        // Write the new state back to the system global settings
        Settings.Global.putInt(contentResolver, SETTING_KEY, newState)

        // Refresh the tile UI immediately
        updateTileState()
    }

    private fun updateTileState() {
        // Ensure the tile is available before attempting to update it
        val tile = qsTile ?: return

        // Read the latest state from the system
        val currentState = Settings.Global.getInt(contentResolver, SETTING_KEY, 0)

        // Update the tile's active/inactive visual state
        tile.state = if (currentState == 1) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.updateTile()
    }

    // Inner class to observe changes made outside of the Quick Settings tile (e.g., via the Settings app)
    private inner class SettingsObserver(handler: Handler) : ContentObserver(handler) {
        override fun onChange(selfChange: Boolean) {
            // Update the tile immediately if the system setting changes
            updateTileState()
        }
    }
}