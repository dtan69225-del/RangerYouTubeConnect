package com.ranger.youtubeconnect

import android.app.Activity
import android.content.pm.PackageManager
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val youtubePackage = "com.google.android.youtube"
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
        }
        root.addView(TextView(this).apply {
            text = "Ranger YouTube Connect"
            textSize = 24f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })
        status = TextView(this).apply {
            textSize = 17f
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 28)
        }
        root.addView(status)
        root.addView(Button(this).apply {
            text = "Kiểm tra YouTube"
            setOnClickListener { refreshStatus() }
        })
        root.addView(Button(this).apply {
            text = "Mở YouTube trên điện thoại"
            setOnClickListener { openYouTube() }
        })
        root.addView(TextView(this).apply {
            text = "Ứng dụng chỉ kiểm tra và mở YouTube trên điện thoại; không chiếu video lên Android Auto."
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 24, 0, 0)
        })
        setContentView(root)
        refreshStatus()
    }

    private fun refreshStatus() {
        try {
            val info = packageManager.getPackageInfo(youtubePackage, 0)
            status.text = "YouTube đã được cài đặt\nPhiên bản: ${info.versionName ?: "Không rõ"}"
        } catch (_: PackageManager.NameNotFoundException) {
            status.text = "Chưa tìm thấy ứng dụng YouTube trên điện thoại."
        }
    }

    private fun openYouTube() {
        val intent = packageManager.getLaunchIntentForPackage(youtubePackage)
        if (intent != null) startActivity(intent)
        else Toast.makeText(this, "Chưa cài đặt YouTube.", Toast.LENGTH_SHORT).show()
    }
}
