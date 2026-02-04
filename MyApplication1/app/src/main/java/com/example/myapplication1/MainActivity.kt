package com.example.myapplication1

import android.os.Bundle
import android.graphics.Color
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val AP = findViewById<TextView>(R.id.AP)
        val btntxtsize = findViewById<Button>(R.id.btntxtsize)
        val btntxtcolor = findViewById<Button>(R.id.btntxtcolor)
        val bgtxtcolor = findViewById<Button>(R.id.bgtxtcolor)

        btntxtsize.setOnClickListener {
            AP.textSize = 60f
        }
        btntxtcolor.setOnClickListener{
            AP.setTextColor(Color.BLUE)
        }
        bgtxtcolor.setOnClickListener {
            AP.setBackgroundColor(Color.RED)
        }


    }
}
