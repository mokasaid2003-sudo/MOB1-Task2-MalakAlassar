package com.lemonade
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var currentStep = 1
    private var squeezeCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById<View>(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val lemonImage: ImageView = findViewById(R.id.lemon_image)
        val lemonText: TextView = findViewById(R.id.lemon_text)

        updateUi(lemonImage, lemonText)

        lemonImage.setOnClickListener {
            when (currentStep) {
                1 -> {
                    currentStep = 2
                    squeezeCount = (2..4).random()
                }
                2 -> {
                    squeezeCount--
                    if (squeezeCount == 0) {
                        currentStep = 3
                    }
                }
                3 -> {
                    currentStep = 4
                }
                4 -> {
                    currentStep = 1
                }
            }
            updateUi(lemonImage, lemonText)
        }
    }

    private fun updateUi(lemonImage: ImageView, lemonText: TextView) {
        when (currentStep) {
            1 -> {
                lemonImage.setImageResource(R.drawable.lemon_tree)
                lemonText.text = "Tap the lemon tree to select a lemon"
            }
            2 -> {
                lemonImage.setImageResource(R.drawable.lemon_squeeze)
                lemonText.text = "Keep tapping the lemon to squeeze it"
            }
            3 -> {
                lemonImage.setImageResource(R.drawable.lemon_drink)
                lemonText.text = "Tap the lemonade to drink it"
            }
            else -> {
                lemonImage.setImageResource(R.drawable.lemon_restart)
                lemonText.text = "Tap the empty glass to start again"
            }
        }
    }
}
