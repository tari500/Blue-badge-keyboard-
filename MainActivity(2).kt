package com.example.bluebadge

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.content.Context
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ImageView
import android.graphics.Color
import android.view.Gravity
import android.view.inputmethod.InputMethodManager

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 28)
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(Color.WHITE)
        }
        val icon = ImageView(this).apply {
            setImageResource(R.drawable.badge)
            layoutParams = LinearLayout.LayoutParams(96, 96)
        }
        val title = TextView(this).apply {
            text = "Your Blue Verification Badge"
            textSize = 22f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 8)
        }
        val description = TextView(this).apply {
            text = "A Facebook-style blue scalloped badge with a white tick. Enable the keyboard, then select it whenever you type."
            textSize = 15f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 24)
        }
        val enable = Button(this).apply {
            text = "1. Enable Blue Badge Keyboard"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        }
        val choose = Button(this).apply {
            text = "2. Select Blue Badge Keyboard"
            setOnClickListener {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showInputMethodPicker()
            }
        }
        val note = TextView(this).apply {
            text = "Note: The keyboard inserts the private-use text character U+E000. The badge graphic is built into the keyboard. Other people may see a blank box unless they have a matching font or app that supports the custom glyph."
            textSize = 13f
            setTextColor(Color.GRAY)
            setPadding(0, 24, 0, 0)
        }
        layout.addView(icon); layout.addView(title); layout.addView(description)
        layout.addView(enable); layout.addView(choose); layout.addView(note)
        setContentView(layout)
    }
}
