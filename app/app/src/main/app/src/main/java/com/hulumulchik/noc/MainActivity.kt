package com.hulumulchik.noc

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private lateinit var clock: TextView
    private val handler = android.os.Handler()

    private val updateClock = object : Runnable {
        override fun run() {
            clock.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.decorView.setBackgroundColor(Color.BLACK)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        clock = TextView(this).apply {
            text = "00:00"
            textSize = 88f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            letterSpacing = -0.07f
            typeface = android.graphics.Typeface.create(
                "sans-serif-light",
                android.graphics.Typeface.NORMAL
            )
        }

        layout.addView(clock)
        setContentView(layout)
        handler.post(updateClock)
    }

    override fun onDestroy() {
        handler.removeCallbacks(updateClock)
        super.onDestroy()
    }
}
