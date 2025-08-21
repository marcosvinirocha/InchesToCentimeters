package com.marcosudia.inchestocentimeters

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var textInputInches: EditText
    private lateinit var textViewInches: TextView
    private lateinit var buttonConvert: Button
    private val inchValue = 2.54

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textInputInches = findViewById(R.id.textInputInches)
        textViewInches = findViewById(R.id.textViewInches)
        buttonConvert = findViewById(R.id.buttonConvert)

        buttonConvert.setOnClickListener {
           if (textInputInches.text.toString().isNotEmpty()){
               val result = textInputInches.text.toString().toDouble() * inchValue
               textViewInches.text = result.toString()
           } else {
               textViewInches.text = getString(R.string.error_message)
           }
        }
    }
}