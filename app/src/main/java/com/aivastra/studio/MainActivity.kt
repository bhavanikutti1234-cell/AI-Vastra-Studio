package com.aivastra.studio

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val pickImage = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(Color.rgb(250, 246, 250))
        }

        val title = TextView(this).apply {
            text = "AI വസ്ത്ര സ്റ്റുഡിയോ"
            textSize = 27f
            setTextColor(Color.rgb(91, 35, 78))
            gravity = Gravity.CENTER
        }
        root.addView(title)

        val intro = TextView(this).apply {
            text = "\nനിങ്ങളുടെ ഫോട്ടോ തിരഞ്ഞെടുക്കൂ."
            textSize = 17f
            gravity = Gravity.CENTER
        }
        root.addView(intro)

        addButton(root, "ഫോട്ടോ തിരഞ്ഞെടുക്കുക") {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, pickImage)
        }

        addButton(root, "സാരി") { show("സാരി") }
        addButton(root, "ചുരിദാർ") { show("ചുരിദാർ") }
        addButton(root, "ഗൗൺ") { show("ഗൗൺ") }
        addButton(root, "മോഡേൺ ഡ്രസ്") { show("മോഡേൺ ഡ്രസ്") }
        addButton(root, "നൈറ്റ് ഡ്രസ്") { show("നൈറ്റ് ഡ്രസ്") }
        addButton(root, "ബിക്കിനി / സ്വിംവെയർ") {
            show("ബിക്കിനി / സ്വിംവെയർ")
        }
        addButton(root, "ഗ്ലാമർ ഫാഷൻ") { show("ഗ്ലാമർ ഫാഷൻ") }

        addButton(root, "AI ചിത്രം തയ്യാറാക്കുക") {
            show("AI സേവനം പിന്നീട് ബന്ധിപ്പിക്കണം")
        }

        setContentView(root)
    }

    private fun show(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun addButton(
        parent: LinearLayout,
        caption: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = caption
            isAllCaps = false
            setOnClickListener { action() }
        }
        parent.addView(button)
    }
}
