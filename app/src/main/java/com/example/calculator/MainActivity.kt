package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var resultTextView: TextView
    private lateinit var previousCalculationTextView: TextView

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        previousCalculationTextView = findViewById(R.id.previousCalculatorTextView)

        // Number Buttons
        val btn0 = findViewById<Button>(R.id.btn0)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)

        // Operation Buttons
        val add = findViewById<Button>(R.id.btnPlus)
        val sub = findViewById<Button>(R.id.btnMinus)
        val mul = findViewById<Button>(R.id.btnMultiply)
        val div = findViewById<Button>(R.id.btnDivide)
        val modulus = findViewById<Button>(R.id.btnModulus)

        // Special Buttons
        val clear = findViewById<Button>(R.id.btnClear)
        val backSpace = findViewById<Button>(R.id.btnBackSpace)
        val equal = findViewById<Button>(R.id.btnEqual)
        val dot = findViewById<Button>(R.id.btnDot)

        btn0.setOnClickListener { appendNumber("0") }
        btn1.setOnClickListener { appendNumber("1") }
        btn2.setOnClickListener { appendNumber("2") }
        btn3.setOnClickListener { appendNumber("3") }
        btn4.setOnClickListener { appendNumber("4") }
        btn5.setOnClickListener { appendNumber("5") }
        btn6.setOnClickListener { appendNumber("6") }
        btn7.setOnClickListener { appendNumber("7") }
        btn8.setOnClickListener { appendNumber("8") }
        btn9.setOnClickListener { appendNumber("9") }
        dot.setOnClickListener { appendNumber(".") }

        add.setOnClickListener { setOperator("+") }
        sub.setOnClickListener { setOperator("-") }
        mul.setOnClickListener { setOperator("x") }
        div.setOnClickListener { setOperator("/") }
        modulus.setOnClickListener { setOperator("%") }

        equal.setOnClickListener { calculateResult() }
        clear.setOnClickListener { clearCalculator() }
        backSpace.setOnClickListener { deleteNumber() }
    }

    private fun appendNumber(number: String) {
        if (isNewOperation){
            resultTextView.text = number
            isNewOperation = false
        } else {
            resultTextView.text = "${resultTextView.text}$number"
        }
    }

    private fun setOperator(op: String) {
        firstNumber = resultTextView.text.toString().toDouble()
        operation = op
        isNewOperation = true
        previousCalculationTextView.text = "$firstNumber $operation"
        resultTextView.text = "0"
    }

    private fun calculateResult() {
        try {
            val secondNumber = resultTextView.text.toString().toDouble()
            val result = when(operation) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "x" -> firstNumber * secondNumber
                "/" -> firstNumber / secondNumber
                "%" -> firstNumber % secondNumber
                else -> secondNumber
            }

            previousCalculationTextView.text = "$firstNumber $operation $secondNumber"
            resultTextView.text = result.toString()
            isNewOperation = true
        } catch (e: Exception) {
            resultTextView.text = "Error"
        }
    }

    private fun clearCalculator(){
        resultTextView.text = "0"
        previousCalculationTextView.text = ""
        firstNumber = 0.0
        operation = ""
        isNewOperation = true
    }

    private fun deleteNumber() {
        val currentText = resultTextView.text
        if (currentText.isNotEmpty() && currentText != "0.0" && currentText != "Error") {
            resultTextView.text = resultTextView.text.dropLast(1)
        } else {
            Toast.makeText(this,"Invalid Operator", Toast.LENGTH_SHORT).show()
        }
    }

}