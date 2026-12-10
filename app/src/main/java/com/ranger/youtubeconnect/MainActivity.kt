package com.ranger.youtubeconnect

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val youtubePackage = "com.google.android.youtube"
    private val androidAutoPackage = "com.google.android.projection.gearhead"
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        root.addView(TextView(this).apply {
            text = "Ranger YouTube Connect"
            textSize = 24f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "KIỂM TRA TƯƠNG THÍCH"
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 8)
        })
        status = TextView(this).apply {
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 20)
        }
        root.addView(status)
        root.addView(Button(this).apply {
            text = "Kiểm tra lại"
            setOnClickListener { refreshStatus() }
        })
        root.addView(Button(this).apply {
            text = "Mở YouTube trên điện thoại"
            setOnClickListener { openPackage(youtubePackage, "YouTube") }
        })
        root.addView(Button(this).apply {
            text = "Mở cài đặt Android Auto"
            setOnClickListener { openAppSettings(androidAutoPackage) }
        })
        root.addView(TextView(this).apply {
            text = "Lưu ý: Android không cung cấp cho ứng dụng thông thường quyền xác nhận chắc chắn xe đang kết nối Android Auto. Hãy cắm cáp dữ liệu hoặc kết nối không dây, mở Android Auto trên màn hình xe và kiểm tra biểu tượng ứng dụng. Ứng dụng này không chiếu video YouTube lên màn hình xe."
            textSize = 14f
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 0)
        })
        setContentView(root)
        refreshStatus()
    }

    private fun getVersion(packageName: String): String? {
        return try {
            packageManager.getPackageInfo(packageName, 0).versionName
        } catch (_: PackageManager.NameNotFoundException) {
            null
        }
    }

    private fun refreshStatus() {
        val youtubeVersion = getVersion(youtubePackage)
        val autoVersion = getVersion(androidAutoPackage)
        val youtubeLine = if (youtubeVersion != null) {
            "YouTube: ĐÃ CÀI – phiên bản $youtubeVersion"
        } else {
            "YouTube: CHƯA TÌM THẤY"
        }
        val autoLine = if (autoVersion != null) {
            "Android Auto: ĐÃ CÀI – phiên bản $autoVersion"
        } else {
            "Android Auto: CHƯA TÌM THẤY (có thể chưa được cài hoặc bị ẩn)"
        }
        status.text = "$youtubeLine\n\n$autoLine\n\nKết nối với Ford Ranger: CHƯA THỂ XÁC NHẬN TỪ ỨNG DỤNG\n\nTương thích YouTube trên màn hình xe: Android Auto không hỗ trợ ứng dụng YouTube video thông thường."
    }

    private fun openPackage(packageName: String, label: String) {
        val intent = packageManager.getLaunchIntentForPackage(packageName)
        if (intent != null) startActivity(intent)
        else Toast.makeText(this, "Không mở được $label. Hãy kiểm tra ứng dụng đã cài chưa.", Toast.LENGTH_LONG).show()
    }

    private fun openAppSettings(packageName: String) {
        if (getVersion(packageName) == null) {
            Toast.makeText(this, "Không tìm thấy Android Auto trên điện thoại.", Toast.LENGTH_LONG).show()
            return
        }
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:$packageName")
        }
        startActivity(intent)
    }
}
