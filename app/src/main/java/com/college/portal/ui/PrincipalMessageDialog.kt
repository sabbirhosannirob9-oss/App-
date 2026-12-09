 package com.college.portal.ui

import android.app.Dialog
import android.content.Context
import android.widget.TextView
import android.view.Gravity

class PrincipalMessageDialog(context: Context) : Dialog(context) {
    init {
        setContentView(TextView(context).apply {
            text = """
                Principal's Message
                Welcome to Fulbariya College.
            """.trimIndent()
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
        })
        window?.setBackgroundDrawableResource(android.R.color.white)
    }
}
