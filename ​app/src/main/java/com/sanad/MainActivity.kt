package com.sanad

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val p = getSharedPreferences("cfg", MODE_PRIVATE)
        val name = EditText(this).apply { hint = "اسم المساعد"; setText(p.getString("name", "سند")) }
        val key = EditText(this).apply { hint = "مفتاح Claude API"; inputType = 129; setText(p.getString("key", "")) }
        fun button(t: String, f: () -> Unit) = Button(this).apply { text = t; setOnClickListener { f() } }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 120, 48, 48)
            addView(name); addView(key)
            addView(button("حفظ") {
                p.edit().putString("name", name.text.toString().trim()).putString("key", key.text.toString().trim()).apply()
                Toast.makeText(context, "تم الحفظ", Toast.LENGTH_SHORT).show()
            })
            addView(button("إذن المايكروفون") { requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 1) })
            addView(button("تفعيل خدمة إمكانية الوصول") { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) })
        })
    }
}
