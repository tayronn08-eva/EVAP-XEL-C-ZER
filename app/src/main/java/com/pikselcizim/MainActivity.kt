package com.pikselcizim

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val yazi = TextView(this)
        yazi.text = "Piksel Çizim çalışıyor"
        yazi.textSize = 24f
        yazi.setPadding(48, 96, 48, 48)
        setContentView(yazi)
    }
}
