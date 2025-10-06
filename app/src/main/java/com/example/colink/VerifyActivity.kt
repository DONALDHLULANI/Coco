package com.example.whatsappclone

import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VerifyActivity : AppCompatActivity() {

    private lateinit var timerText: TextView
    private lateinit var infoText: TextView
    private lateinit var otpFields: Array<EditText>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify)

        timerText = findViewById(R.id.timerText)
        infoText = findViewById(R.id.infoText)

        // receive phone number passed from MainActivity (if any)
        val phone = intent.getStringExtra("phone") ?: ""
        if (phone.isNotEmpty()) {
            infoText.text = "You’ve tried to register $phone recently. Wait before requesting an SMS or call with your code. Wrong number?"
        }

        // hook up the 6 otp fields
        otpFields = arrayOf(
            findViewById(R.id.otp1),
            findViewById(R.id.otp2),
            findViewById(R.id.otp3),
            findViewById(R.id.otp4),
            findViewById(R.id.otp5),
            findViewById(R.id.otp6)
        )

        // add text watchers to auto advance/backspace behavior
        for (i in otpFields.indices) {
            otpFields[i].addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    val textLen = s?.length ?: 0
                    if (textLen == 1 && i < otpFields.size - 1) {
                        otpFields[i + 1].requestFocus()
                    } else if (textLen == 0 && i > 0) {
                        // when user deletes, move focus back
                        otpFields[i - 1].requestFocus()
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })
        }

        // simple 20-second countdown
        object : CountDownTimer(20_000, 1_000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                timerText.text = "You may request a new code in 0:${String.format("%02d", seconds)}"
            }
            override fun onFinish() {
                timerText.text = "You can request a new code now."
            }
        }.start()
    }