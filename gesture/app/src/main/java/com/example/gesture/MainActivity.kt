package com.example.gesture

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gestureDetector: GestureDetector
    private lateinit var tv: TextView

    @SuppressLint("ClickableViewAccessibility", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tv = findViewById(R.id.tv)

        gestureDetector = GestureDetector(
            this,
            object : GestureDetector.SimpleOnGestureListener() {

                override fun onLongPress(e: MotionEvent) {
                    tv.text = "Long Press"
                    Toast.makeText(this@MainActivity, "Long Press", Toast.LENGTH_SHORT).show()
                }
                override fun onDoubleTap(e: MotionEvent): Boolean {
                    tv.text = "Double Tap"
                    Toast.makeText(context=this@MainActivity, "Double Tap", Toast.LENGTH_SHORT).show() )
            })

        tv.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }
    }
}



