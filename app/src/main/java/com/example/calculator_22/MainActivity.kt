package com.example.calculator_22

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    //ประกาศตัวแปร
    private lateinit var display: TextView  //แสดงผลตัวเลขฝแสดงผลลัพธ์
    private var current = "" //ค่าปัจจุบันที่กำลังพิมพ์
    private var operator = "" //เครื่องหมายที่เราเลือก(+,-,*,/)
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperation = true






    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //เชื่อม display เข้ากับ layout
        display = findViewById(R.id.txtDisplay)

        val  numberButton = listOf(
            R.id.btnnum0,
            R.id.btnnum1,
            R.id.btnnum2,
            R.id.btnnum3,
            R.id.btnnum4,
            R.id.btnnum5,
            R.id.btnnum6,
            R.id.btnnum7,
            R.id.btnnum8,
            R.id.btnnum9,

        )
        for (id in numberButton){
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }

        //ปุ่มเครื่องหมายพื้นฐาน
        findViewById<Button>(R.id.btnplus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnminus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.btntimes).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.btnMod).setOnClickListener { operatorClicked("%") }

        //ปุ่มเครื่องหมายพิเศษ
        findViewById<Button>(R.id.btnequal).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btndecimal).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnnumPlusMinus).setOnClickListener { toggleSign() }
        findViewById<Button>(R.id.btnDelete).setOnClickListener { backSpace() }
    }
    //เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String){
        if (isNewOperation){ //ถ้าเป้นการเริ้มใหม่ ให้ทำการล้างหน้าจอก่อน
            display.text =""
            isNewOperation = false
        }
        current += value //เพิ่มค่าตัวเลขที่ต่อท้าย
        display.text = current //ให้แสดงคำบนหน้าจอ
    }
    //เมื่อกดเครื่องหมาย
    private  fun operatorClicked(op: String){
        if (current.isNotEmpty()){ //ต้องมีตัวเลขก่อน ถึงจะเลือกเครื่องหมายได้
            firstNumber = current.toDouble()
            operator = op
            current = "" //เครียร์หน้าจอเพื่อรอรับตัวเลขถัดไป
        }
    }
    //เมื่อกดปุ่ม เท่ากับ (คำนวน)
    private fun calculateResult(){
        if (current.isNotEmpty()){
            secondNumber = current.toDouble()
            result = when(operator){
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }
            //ถ้าหารด้วย 0 แสดงข้อความว่า Error "Can not devided by zero"
            display.text = if (result.isNaN()) "Can not devided by zero" else result.toString()
            current = result.toString()
            isNewOperation = true
        }
    }
    //เมื้อต้องการเคลียข้อมูล
    private fun clearAll(){
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        display.text = "0"
        isNewOperation = true
    }
    //เพิ่มจุดทศนิยมในชุดตัวเลข
    private fun addDot(){
        if (!current.contains(".")){
            if (current.isEmpty()) current ="0"
            current += "."
            display.text = current
        }
    }
    //ปุ่มเปลี่ยนเครื่องหมาย (+) -> (-),(-) -> (+)
    private fun toggleSign(){
        if (current.isNotEmpty() && current != "0"){
            current = if (current.startsWith("-")) {
                current.substring(1)
            }else{
                "-$current"
            }
            display.text = current
        }
    }
    //ปุ่มลบทีละตัว
    private fun backSpace(){
        if (isNewOperation) return //ถ้าจอกำลังแสดงผลลัพธ์อยู่ จะไม่ให้ทำการลบทีละตัว

        if (current.isNotEmpty()){
            current = current.dropLast(1) //ตัดตัวสุดท้ายออกทีละ1ตัว

            if (current == "-" || current.isEmpty()) {
                current = ""
                display.text = "0"
            } else {
                display.text = current
            }

        }
    }

}