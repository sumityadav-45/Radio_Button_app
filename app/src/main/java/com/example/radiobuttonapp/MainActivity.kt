package com.example.radiobuttonapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Title update
        supportActionBar?.hide() // Modern look ke liye bar hide kar sakte hain

        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val button = findViewById<Button>(R.id.submitButton)
        val result = findViewById<TextView>(R.id.resultText)
        val mainLayout = findViewById<View>(R.id.mainLayout) // ScrollView as main layout

        button.setOnClickListener {
            val checkedId = radioGroup.checkedRadioButtonId

            if (checkedId != -1) {
                val selectedRB = findViewById<RadioButton>(checkedId)
                val colorName = selectedRB.text.toString()

                result.text = "Theme Applied: $colorName"
                Toast.makeText(this, "Changed to $colorName", Toast.LENGTH_SHORT).show()

                // Color Map for better efficiency
                val colorCode = when (colorName) {
                    "Red" -> "#D32F2F"
                    "Green" -> "#388E3C"
                    "Blue" -> "#1976D2"
                    "Orange" -> "#F57C00"
                    "Cyan" -> "#0097A7"
                    "Magenta" -> "#C2185B"
                    else -> "#121212"
                }

                mainLayout.setBackgroundColor(Color.parseColor(colorCode))

            } else {
                Toast.makeText(this, "Please select a color first!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}