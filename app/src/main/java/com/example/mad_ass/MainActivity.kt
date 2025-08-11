package com.example.mad_ass

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    lateinit var counterTextView : TextView
    lateinit var btnCounter: Button
    lateinit var bntStartService: Button
    var counter = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        counterTextView=findViewById(R.id.counterText)
        btnCounter=findViewById(R.id.btnCounter)
        bntStartService=findViewById(R.id.btnStartService)

        btnCounter.setOnClickListener {
            counter++
            counterTextView.text="Click Count $counter"

        }

        bntStartService.setOnClickListener {
            val intent = Intent(this, CounterService::class.java)
            intent.putExtra("counterValue",counter)
            startService(intent)
        }
    }

    override fun onPause() {
        super.onPause()
        counter = 0
        Log.d("MainActivity", "Counter reset in onPause()")
    }

    override fun onResume() {
        super.onResume()
        counterTextView.text="Click Count $counter"
        Log.d("MainActivity", "Counter Updated in onResume()")
    }
}