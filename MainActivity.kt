package com.noc.clock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.view.ViewGroup
import android.os.Handler
import android.os.Looper
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var clock: ClockPreview
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(8, 9, 12)
        window.navigationBarColor = Color.rgb(8, 9, 12)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(22), dp(28), dp(22), dp(20))
            setBackgroundColor(Color.rgb(8, 9, 12))
        }
        val heading = TextView(this).apply {
            text = "NOC  /  PREVIEW"
            textSize = 13f
            letterSpacing = .18f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        root.addView(heading, LinearLayout.LayoutParams(-1, dp(36)))
        clock = ClockPreview(this)
        root.addView(clock, LinearLayout.LayoutParams(-1, 0, 1f).apply { topMargin = dp(18); bottomMargin = dp(18) })
        addControl(root, "РАСТЯЖЕНИЕ ЦИФР", 0, 100, 58) { clock.stretch = .82f + it / 100f * .48f; clock.invalidate() }
        addControl(root, "РАЗМЕР ЧАСОВ", 0, 100, 72) { clock.scale = .78f + it / 100f * .42f; clock.invalidate() }
        addControl(root, "ПРОЗРАЧНОСТЬ СТЕКЛА", 0, 100, 68) { clock.glass = it / 100f; clock.invalidate() }
        val note = TextView(this).apply {
            text = "Визуальный прототип · системная интеграция пока недоступна сторонним приложениям"
            textSize = 11f
            setTextColor(0xFF858891.toInt())
            gravity = Gravity.CENTER
            setPadding(0, dp(16), 0, 0)
        }
        root.addView(note, LinearLayout.LayoutParams(-1, dp(48)))
        setContentView(root)
    }

    private fun addControl(root: LinearLayout, title: String, min: Int, max: Int, initial: Int, change: (Int) -> Unit) {
        val label = TextView(this).apply {
            text = title
            textSize = 10f
            letterSpacing = .12f
            setTextColor(0xFFB8BBC4.toInt())
        }
        root.addView(label, LinearLayout.LayoutParams(-1, dp(22)))
        val bar = SeekBar(this).apply {
            this.max = max - min
            progress = initial - min
            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) = change(progress + min)
                override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: SeekBar?) {}
            })
        }
        root.addView(bar, LinearLayout.LayoutParams(-1, dp(36)))
    }

    private inner class ClockPreview(context: android.content.Context) : View(context) {
        var stretch = 1.10f
        var scale = 1.06f
        var glass = .68f
        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private val bounds = RectF()
        private val minuteRefresh = object : Runnable {
            override fun run() { invalidate(); postDelayed(this, 60_000L) }
        }
        override fun onAttachedToWindow() { super.onAttachedToWindow(); post(minuteRefresh) }
        override fun onDetachedFromWindow() { removeCallbacks(minuteRefresh); super.onDetachedFromWindow() }
        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)
            val w = width.toFloat(); val h = height.toFloat()
            // Subtle abstract wallpaper backdrop, generated locally (no image/network dependency).
            paint.shader = android.graphics.RadialGradient(w * .52f, h * .30f, w * .9f,
                intArrayOf(0xFF59606D.toInt(), 0xFF222733.toInt(), 0xFF0B0D12.toInt()), null, android.graphics.Shader.TileMode.CLAMP)
            canvas.drawRect(0f, 0f, w, h, paint)
            paint.shader = null
            paint.color = 0x223F4858
            canvas.drawCircle(w * .82f, h * .72f, w * .42f, paint)

            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                typeface = Typeface.create("sans-serif", Typeface.NORMAL)
                textSize = h * .22f * scale
                textAlign = Paint.Align.CENTER
                color = Color.WHITE
                alpha = (150 + glass * 105).toInt().coerceIn(0, 255)
                style = Paint.Style.FILL
                setShadowLayer(18f, 0f, 5f, 0xAA000000.toInt())
            }
            canvas.save()
            canvas.translate(w / 2f, h * .39f)
            canvas.scale(1f, stretch)
            canvas.drawText(time, 0f, 0f, textPaint)
            canvas.restore()

            // Glass highlight / soft outline behind the clock.
            paint.style = Paint.Style.STROKE
            paint.strokeWidth = 1.2f
            paint.color = Color.argb((glass * 72).toInt(), 255, 255, 255)
            bounds.set(w * .08f, h * .18f, w * .92f, h * .57f)
            canvas.drawRoundRect(bounds, 28f, 28f, paint)
            paint.style = Paint.Style.FILL
            paint.color = 0xDDE9EDF5.toInt()
            paint.textSize = 15f
            paint.typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
            paint.textAlign = Paint.Align.CENTER
            canvas.drawText(SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date()), w / 2f, h * .64f, paint)
            paint.color = 0x99FFFFFF.toInt()
            paint.textSize = 12f
            canvas.drawText("ПРЕДПРОСМОТР ЭКРАНА БЛОКИРОВКИ", w / 2f, h * .70f, paint)
        }
    }
}
