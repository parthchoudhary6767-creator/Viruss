package com.example.gesturebot

import android.app.Activity
import android.os.Bundle
import android.provider.Settings
import android.content.Intent
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val title = TextView(this).apply {
            text = "GestureBot"
            textSize = 26f
            gravity = Gravity.CENTER
            setPadding(24, 36, 24, 24)
        }

        val info = TextView(this).apply {
            text = "Enable the accessibility service in Android Settings, then tap Start."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(24, 12, 24, 24)
        }

        val enable = Button(this).apply {
            text = "Open Accessibility Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        val start = Button(this).apply {
            text = "Start Gesture Automation"
            setOnClickListener {
                val service = GestureService.instance
                if (service != null) {
                    service.runSequence()
                    Toast.makeText(this@MainActivity, "Automation started", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@MainActivity, "Enable GestureBot accessibility service first", Toast.LENGTH_LONG).show()
                }
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 20, 20, 20)
            addView(title)
            addView(info)
            addView(enable)
            addView(start)
        }
        setContentView(layout)
    }
}
