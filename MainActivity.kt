package com.hulumulchik.noc

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.os.Handler
import android.os.Looper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(8, 9, 11))
            setPadding(24, 64, 24, 36)
        }
        val title = TextView(this).apply {
            text = "NOC  /  PREVIEW"
            setTextColor(Color.rgb(155, 160, 168))
            textSize = 12f
            letterSpacing = 0.18f
        }
        root.addView(title)
        val clock = OversizedClock(this)
        root.addView(clock, LinearLayout.LayoutParams(-1, 0, 1f))
        val note = TextView(this).apply {
            text = "NOTHING OVERSIZED CLOCK\nVisual prototype · Native system clock integration is not enabled"
            setTextColor(Color.rgb(125, 130, 138))
            textSize = 11f
            letterSpacing = 0.08f
            gravity = android.view.Gravity.CENTER
        }
        root.addView(note)
        setContentView(root)
    }
}

private class OversizedClock(context: android.content.Context) : View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.WHITE
        typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        textAlign = Paint.Align.CENTER
        textScaleX = 0.78f
        setShadowLayer(18f, 0f, 5f, 0x553F4652)
    }
    private val small = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = 0xFFB7BBC2.toInt()
        textAlign = Paint.Align.CENTER
        textSize = 28f
        letterSpacing = 0.08f
        typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    }
    private val handler = Handler(Looper.getMainLooper())
    private val tick = object : Runnable {
        override fun run() { invalidate(); handler.postDelayed(this, 1000) }
    }
    override fun onAttachedToWindow() { super.onAttachedToWindow(); handler.post(tick) }
    override fun onDetachedFromWindow() { handler.removeCallbacks(tick); super.onDetachedFromWindow() }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val now = Date()
        val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
        val date = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(now).uppercase(Locale.getDefault())
        paint.textSize = (width.coerceAtMost(height) * 0.285f).coerceIn(88f, 220f)
        val centerY = height * 0.48f
        canvas.drawText(time, width / 2f, centerY, paint)
        small.textSize = (width * 0.045f).coerceIn(15f, 25f)
        canvas.drawText(date, width / 2f, centerY + paint.textSize * 0.72f, small)
    }
}
