package com.example.whatsappclone

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val countrySpinner = findViewById<Spinner>(R.id.countrySpinner)
        val countryCode = findViewById<EditText>(R.id.countryCode)
        val phoneNumber = findViewById<EditText>(R.id.phoneNumber)
        val nextButton = findViewById<Button>(R.id.nextButton)

        val countries = arrayOf("South Africa", "United States", "India", "United Kingdom")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, countries)
        countrySpinner.adapter = adapter

        nextButton.setOnClickListener {
            val fullNumber = "${countryCode.text}${phoneNumber.text}"
            Toast.makeText(this, "Number entered: $fullNumber", Toast.LENGTH_SHORT).show()
        }
    }
}