package com.example.bluebadge

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class BadgeImeService : InputMethodService() {
    private fun key(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            textSize = 17f
            isAllCaps = false
            setPadding(4, 4, 4, 4)
            setOnClickListener { action() }
        }

    override fun onCreateInputView(): View {
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
            setBackgroundColor(Color.rgb(239, 242, 247))
        }
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        val badge = ImageView(this).apply {
            setImageResource(R.drawable.badge)
            contentDescription = "Custom blue badge character U+E000"
            scaleType = ImageView.ScaleType.FIT_CENTER
            // U+E000 is a Private Use Area character. Its appearance depends
            // on a font installed by the device or receiving app.
            setOnClickListener { currentInputConnection?.commitText("\uE000", 1) }
            layoutParams = LinearLayout.LayoutParams(58, 58).apply { setMargins(6, 4, 6, 4) }
        }
        row.addView(badge)
        row.addView(key("Space") { currentInputConnection?.commitText(" ", 1) })
        row.addView(key("⌫") { currentInputConnection?.deleteSurroundingText(1, 0) })
        row.addView(key("↵") { currentInputConnection?.commitText("\n", 1) })
        panel.addView(row)
        panel.addView(TextView(this).apply {
            text = "Tap the badge to insert your custom character (U+E000)"
            textSize = 12f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(4, 4, 4, 4)
        })
        return panel
    }
}
