package com.example.signtificantcalculator

import android.R
import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.signtificantcalculator.activity_main
import com.example.signtificantcalculator.txtResult
import kotlin.math.cos
import kotlin.math.log10
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

private val Unit.activity_main: Any
private val Unit.txtResult: Int
private val Unit.activity_main: Any

class MainActivity : AppCompatActivity() {
    var txtResult: TextView? = null

    var firstNumber: Double = 0.0
    var operator: String = ""
    var isNewNumber: Boolean = true

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtResult = findViewById<TextView?>(R.id.txtResult)
    }

    // Number Click
    fun onClickNumber(view: View?) {
        val button = view as Button
        val number = button.getText().toString()

        if (isNewNumber) {
            txtResult!!.setText(number)
            isNewNumber = false
        } else {
            txtResult!!.append(number)
        }
    }

    // Operator Click (+ - × ÷)
    fun onClickOperator(view: View?) {
        val button = view as Button
        operator = button.getText().toString()
        firstNumber = txtResult!!.getText().toString().toDouble()
        isNewNumber = true
    }

    // Equal Click
    fun onClickEqual(view: View?) {
        val secondNumber = txtResult!!.getText().toString().toDouble()
        var result = 0.0

        when (operator) {
            "+" -> result = firstNumber + secondNumber
            "-" -> result = firstNumber - secondNumber
            "×" -> result = firstNumber * secondNumber
            "÷" -> result = firstNumber / secondNumber
        }

        txtResult!!.setText(result.toString())
        isNewNumber = true
    }

    // Clear
    fun onClickClear(view: View?) {
        txtResult!!.setText("0")
        firstNumber = 0.0
        operator = ""
        isNewNumber = true
    }

    // Scientific Functions
    fun onClickFunction(view: View?) {
        val button = view as Button
        val function = button.getText().toString()

        val number = txtResult!!.getText().toString().toDouble()
        var result = 0.0

        when (function) {
            "SIN" -> result = sin(Math.toRadians(number))
            "COS" -> result = cos(Math.toRadians(number))
            "TAN" -> result = tan(Math.toRadians(number))
            "LOG" -> result = log10(number)
            "√" -> result = sqrt(number)
        }

        txtResult!!.setText(result.toString())
        isNewNumber = true
    }
}