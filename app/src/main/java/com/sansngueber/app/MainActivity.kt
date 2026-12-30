package com.sansngueber.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private var connected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.parseColor("#0B1220"))
        layout.setPadding(60, 60, 60, 60)

        val title = TextView(this)
        title.text = "SansNgueber"
        title.textSize = 36f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "Déconnecté"
        status.textSize = 18f
        status.setTextColor(Color.parseColor("#94A3B8"))
        status.gravity = Gravity.CENTER
        status.setPadding(0, 30, 0, 60)

        val button = Button(this)
        button.text = "CONNECT"
        button.textSize = 20f
        button.setOnClickListener {
            connected = !connected
            button.text = if (connected) "DISCONNECT" else "CONNECT"
            status.text = if (connected) "Connecté" else "Déconnecté"
            status.setTextColor(
                if (connected) Color.parseColor("#22C55E")
                else Color.parseColor("#94A3B8")
            )
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)
        setContentView(layout)
    }
}
