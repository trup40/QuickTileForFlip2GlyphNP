package com.eagle.fliptoglyph

import android.Manifest
import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvTitle = findViewById<TextView>(R.id.tvStatusTitle)
        val tvMessage = findViewById<TextView>(R.id.tvStatusMessage)
        val layoutAdb = findViewById<LinearLayout>(R.id.layoutAdbCommand)
        val tvAdbCommand = findViewById<TextView>(R.id.tvAdbCommand) // Yeni eklediğimiz ID

        // Check if the app has been granted the WRITE_SECURE_SETTINGS permission
        val hasPermission = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.WRITE_SECURE_SETTINGS
        ) == PackageManager.PERMISSION_GRANTED

        if (hasPermission) {
            tvTitle.text = "Everything is Ready!"
            tvMessage.text = "Permission granted. You can now safely close this app and add the 'Flip to Glyph' tile from your Quick Settings panel."
            layoutAdb.visibility = View.GONE
        } else {
            tvTitle.text = "Permission Required"
            tvMessage.text = "To toggle system settings, you need to grant the secure settings permission via ADB or a local shell."
            layoutAdb.visibility = View.VISIBLE

            // Click listener for one-tap copying
            tvAdbCommand.setOnClickListener {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("ADB Command", tvAdbCommand.text.toString().trim())
                clipboard.setPrimaryClip(clip)

                // Show a brief popup confirming the copy action
                Toast.makeText(this, "Command copied to clipboard!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}