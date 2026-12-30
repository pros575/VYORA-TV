package com.vyora.tv

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val main = LinearLayout(this)
    main.orientation = LinearLayout.VERTICAL
    main.setPadding(24, 35, 24, 24)
    main.setBackgroundColor(Color.rgb(10, 12, 25))

    val logo = TextView(this)
    logo.text = "VYORA+"
    logo.textSize = 34f
    logo.setTextColor(Color.rgb(0, 210, 255))
    logo.gravity = Gravity.CENTER
    logo.setPadding(0, 20, 0, 25)
    main.addView(logo)

    val welcome = TextView(this)
    welcome.text = "Entertainment Without Limits"
    welcome.textSize = 22f
    welcome.setTextColor(Color.WHITE)
    welcome.gravity = Gravity.CENTER
    main.addView(welcome)

    addSection(main, "LIVE TV")
    addSection(main, "MOVIES")
    addSection(main, "TV SERIES")
    addSection(main, "SPORTS")
    addSection(main, "KIDS")

    val footer = TextView(this)
    footer.text = "Your World. Your Entertainment."
    footer.textSize = 14f
    footer.setTextColor(Color.LTGRAY)
    footer.gravity = Gravity.CENTER
    footer.setPadding(0, 30, 0, 10)
    main.addView(footer)

    setContentView(main)
}

private fun addSection(
    layout: LinearLayout,
    title: String
) {
    val item = TextView(this)
    item.text = title
    item.textSize = 19f
    item.setTextColor(Color.WHITE)
    item.setBackgroundColor(Color.rgb(28, 34, 55))
    item.gravity = Gravity.CENTER_VERTICAL
    item.setPadding(20, 22, 20, 22)

    val params = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )
    params.setMargins(0, 12, 0, 0)

    layout.addView(item, params)
}

}
