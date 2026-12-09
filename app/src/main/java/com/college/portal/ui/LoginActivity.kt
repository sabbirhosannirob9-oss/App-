package com.college.portal.ui

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.college.portal.data.SupabaseRepository
import com.college.portal.util.SessionManager

class LoginActivity : PortalActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val body = page("Student & Admin Portal")
        body.addView(Ui.text(this, "ফুলবাড়ীয়া কলেজ, ময়মনসিংহ", 22f, true))
        body.addView(Ui.text(this, "Fulbariya College, Mymensingh", 15f, true))
        body.addView(Ui.text(this, "Choose your portal"))
        val role = Spinner(this).apply {
            adapter = ArrayAdapter(this@LoginActivity, android.R.layout.simple_spinner_dropdown_item, listOf("Student", "Guest", "Admin"))
        }
        body.addView(role)
        val email = Ui.field(this, "Student Email")
        email.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        body.addView(email)
        val password = Ui.field(this, "Password")
        password.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        body.addView(password)
        body.addView(Ui.button(this, "Sign In") {
            when (role.selectedItem.toString()) {
                "Guest" -> {
                    SessionManager(this).role = "guest"
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                }
                else -> {
                    val selectedRole = role.selectedItem.toString().lowercase()
                    SupabaseRepository().signIn(email.text.toString().trim(), password.text.toString()) { result ->
                        runOnUiThread {
                            result.onSuccess { response ->
                                val session = SessionManager(this)
                                session.accessToken = response.optString("access_token")
                                session.refreshToken = response.optString("refresh_token")
                                session.userId = response.optJSONObject("user")?.optString("id")
                                session.role = selectedRole
                                startActivity(Intent(this, MainActivity::class.java))
                                finish()
                            }.onFailure { Ui.toast(this, it.message ?: "Sign in failed") }
                        }
                    }
                }
            }
        })
        body.addView(Ui.text(this, "Continue without an account" , 14f, true))
        body.addView(Ui.button(this, "Continue as Guest") {
            SessionManager(this).role = "guest"
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        })
        body.addView(Ui.text(this, "New student? Create your account below." , 15f, true))
        body.addView(Ui.button(this, "New Student? Register Here") {
            startActivity(Intent(this, StudentRegistrationActivity::class.java))
        })
    }
}
