package com.pikselcizim

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val kutu = LinearLayout(this)
        kutu.orientation = LinearLayout.VERTICAL
        kutu.setPadding(48, 96, 48, 48)

        val yazi = TextView(this)
        yazi.text = "Piksel Çizim"
        yazi.textSize = 24f
        kutu.addView(yazi)

        val izin = Button(this)
        izin.text = "1) Üstte gösterme iznini ver"
        izin.setOnClickListener {
            val i = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + packageName)
            )
            startActivity(i)
        }
        kutu.addView(izin)

        val baslat = Button(this)
        baslat.text = "2) Simgeyi başlat"
        baslat.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                startService(Intent(this, FloatingService::class.java))
            } else {
                Toast.makeText(this, "Önce 1. düğmeyle izni ver", Toast.LENGTH_LONG).show()
            }
        }
        kutu.addView(baslat)

        val durdur = Button(this)
        durdur.text = "3) Simgeyi durdur"
        durdur.setOnClickListener {
            stopService(Intent(this, FloatingService::class.java))
        }
        kutu.addView(durdur)

        setContentView(kutu)
    }
}
