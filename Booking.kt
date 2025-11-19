package com.example.hostelbooking

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Booking : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_booking)
        lateinit var amount : EditText
        lateinit var checkin : EditText
        lateinit var book : Button
        amount = findViewById(R.id.amountEt);
        book = findViewById(R.id.bt1);

        amount = findViewById(R.id.amountEt)
        book = findViewById(R.id.bt1)
        checkin = findViewById(R.id.checkInEt)
        book.setOnClickListener {

            val a = amount.text.toString()
            val b = checkin.text.toString()
            if (a.isEmpty() || b.isEmpty()) {
                Toast.makeText(this, "Kindly enter the missing details!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Booking Successful!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}