package com.example.randomnumber

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import kotlin.random.Random

class MainActivity : Activity() {

    private lateinit var minimumInput: EditText
    private lateinit var maximumInput: EditText
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.decorView.layoutDirection = View.LAYOUT_DIRECTION_RTL
        setContentView(createContent())
    }

    private fun createContent(): View {
        val background = Color.rgb(247, 245, 252)
        val purple = Color.rgb(103, 80, 164)
        val dark = Color.rgb(35, 32, 40)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(24), dp(28), dp(24), dp(24))
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "اختيار رقم عشوائي"
            textSize = 28f
            setTextColor(dark)
            gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }

        root.addView(title, matchWrap())

        val subtitle = TextView(this).apply {
            text = "حدّد النطاق ثم اضغط الزر لاختيار رقم"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(24))
        }

        root.addView(subtitle, matchWrap())

        minimumInput = numberField("الحد الأدنى", "1")
        maximumInput = numberField("الحد الأقصى", "100")

        root.addView(minimumInput, matchWrap())
        root.addView(maximumInput, matchWrap())

        resultText = TextView(this).apply {
            text = "—"
            textSize = 64f
            setTextColor(purple)
            gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setPadding(0, dp(30), 0, dp(24))
            contentDescription = "الرقم المختار"
        }

        root.addView(resultText, matchWrap())

        val chooseButton = Button(this).apply {
            text = "اختيار رقم"
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(purple)
            setOnClickListener {
                chooseRandomNumber()
            }
        }

        root.addView(chooseButton, buttonLayout())

        val resetButton = Button(this).apply {
            text = "مسح النتيجة"
            textSize = 16f
            setOnClickListener {
                minimumInput.setText("1")
                maximumInput.setText("100")
                resultText.text = "—"
            }
        }

        root.addView(resetButton, buttonLayout())

        return root
    }

    private fun numberField(label: String, value: String): EditText {
        return EditText(this).apply {
            hint = label
            setText(value)
            textSize = 18f

            inputType =
                InputType.TYPE_CLASS_NUMBER or
                InputType.TYPE_NUMBER_FLAG_SIGNED

            gravity = Gravity.CENTER_VERTICAL or Gravity.END
            setSingleLine(true)
            setPadding(dp(16), 0, dp(16), 0)

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(58)
            ).apply {
                bottomMargin = dp(12)
            }

            contentDescription = label
        }
    }

    private fun chooseRandomNumber() {
        val minimum = minimumInput.text.toString().trim().toLongOrNull()
        val maximum = maximumInput.text.toString().trim().toLongOrNull()

        if (minimum == null || maximum == null) {
            showError("أدخل رقمين صحيحين أولاً")
            return
        }

        if (minimum > maximum) {
            showError("الحد الأدنى يجب أن يكون أصغر من أو يساوي الحد الأقصى")
            return
        }

        if (minimum == Long.MIN_VALUE && maximum == Long.MAX_VALUE) {
            showError("النطاق كبير جداً")
            return
        }

        val selected = Random.nextLong(minimum, maximum + 1)
        resultText.text = selected.toString()
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun matchWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
    }

    private fun buttonLayout(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            dp(58)
        ).apply {
            bottomMargin = dp(10)
        }
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }
}
