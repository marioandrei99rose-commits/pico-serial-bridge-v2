package com.example.picobridge
import android.app.Service
import android.content.Intent
import android.os.IBinder
class SerialBridgeService : Service() {
  override fun onBind(intent: Intent?): IBinder? = null
}
