package com.example.cryptoidxsignalpro

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.WindowManager
import android.widget.TextView
import kotlin.random.Random

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private lateinit var overlayView: android.view.View
    private lateinit var signalText: TextView
    private val handler = Handler(Looper.getMainLooper())
    private var seconds = 30

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()

        overlayView = LayoutInflater.from(this).inflate(R.layout.overlay_layout, null)
        signalText = overlayView.findViewById(R.id.overlaySignal)

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.CENTER_HORIZONTAL

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        windowManager.addView(overlayView, params)

        startTimer()
    }

    private fun startTimer() {
        handler.post(object : Runnable {
            override fun run() {
                seconds--
                if (seconds <= 0) {
                    val signal = if (Random.nextBoolean()) "CALL" else "PUT"
                    signalText.text = "Crypto IDX Signal: $signal"
                    seconds = 30
                }
                handler.postDelayed(this, 1000)
            }
        })
    }
}