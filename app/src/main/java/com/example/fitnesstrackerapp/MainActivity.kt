package com.example.fitnesstrackerapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var steps = 0
    private val goal = 10000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val stepsText = findViewById<TextView>(R.id.stepsText)
        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val percentage = findViewById<TextView>(R.id.percentage)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            val input = EditText(this)

            AlertDialog.Builder(this)
                .setTitle("Enter Steps")
                .setView(input)
                .setPositiveButton("Update") { _, _ ->
                    val newSteps = input.text.toString().toIntOrNull()
                    if (newSteps != null) {
                        steps = newSteps
                        stepsText.text = "$steps Steps"

                        val progress = (steps * 100) / goal
                        progressBar.progress = progress
                        percentage.text = "$progress%"

                        if (progress >= 100) {
                            Toast.makeText(this, "Goal Completed 🎉", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }
}