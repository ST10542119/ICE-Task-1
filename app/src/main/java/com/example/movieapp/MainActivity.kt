package com.example.movieapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.edtMovieName)
        val ratingInput = findViewById<EditText>(R.id.edtRating)
        val btnCheck = findViewById<Button>(R.id.btnClick)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val resultText = findViewById<TextView>(R.id.txtFilm)

        btnCheck.setOnClickListener {

            val name = nameInput.text.toString().trim()

            if (name.isEmpty()) {
                resultText.text = "Please enter a movie name."
                return@setOnClickListener
            }

            val ratingText = ratingInput.text.toString().trim()

            if (ratingText.isEmpty()) {
                resultText.text = "Please enter a valid rating"
                return@setOnClickListener
            }

            val rating = ratingText.toIntOrNull()

            if (rating == null) {
                resultText.text = "Please enter a valid rating"
            } else if (rating in 0..4) {
                resultText.text = "$name has a rating of $rating and is not a great movie."
            } else if (rating in 5..7) {
                resultText.text = "$name has a rating of $rating and It's okay."
            } else if (rating in 8..10) {
                resultText.text = "$name has a rating of $rating and is great movie!"
            } else {
                resultText.text = "Please enter a valid rating."
            }
        }
        btnReset.setOnClickListener {
            nameInput.text.clear()
            ratingInput.text.clear()
            resultText.text = ""
        }
    }
}
