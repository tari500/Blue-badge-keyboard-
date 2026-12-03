package com.example.bluebadge

import android.inputmethodservice.InputMethodService
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.TextView
import android.view.inputmethod.InputConnection

class BadgeImeService : InputMethodService() {
    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(12, 12, 12, 12)
            background = GradientDrawable().apply {
                setColor(Color.rgb(245, 246, 248))
                cornerRadius = 18f
            }
        }
        val row = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            orientation = LinearLayout.HORIZONTAL
        }
        val badgeButton = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(18, 10, 18, 10)
            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 14f
                setStroke(1, Color.LTGRAY)
            }
            setOnClickListener {
                // U+E000 is a private-use placeholder. It is not a universally rendered emoji.
                currentInputConnection?.commitText("\uE000", 1)
            }
        }
        val image = ImageView(this).apply {
            setImageResource(R.drawable.badge)
            layoutParams = LinearLayout.LayoutParams(36, 36)
        }
        val label = TextView(this).apply {
            text = "  Insert blue badge"
            textSize = 16f
            setTextColor(Color.BLACK)
        }
        badgeButton.addView(image); badgeButton.addView(label)
        val space = TextView(this).apply {
            text = "   Space   "
            textSize = 15f
            setTextColor(Color.DKGRAY)
            setPadding(10, 16, 10, 16)
            setOnClickListener { currentInputConnection?.commitText(" ", 1) }
        }
        val back = TextView(this).apply {
            text = "⌫"
            textSize = 22f
            setTextColor(Color.DKGRAY)
            setPadding(18, 12, 18, 12)
            setOnClickListener { currentInputConnection?.deleteSurroundingText(1, 0) }
        }
        row.addView(badgeButton); row.addView(space); row.addView(back)
        val hint = TextView(this).apply {
            text = "Tap the badge to insert its custom text code"
            textSize = 12f
            setTextColor(Color.GRAY)
            setPadding(0, 8, 0, 0)
        }
        root.addView(row); root.addView(hint)
        return root
    }
}
