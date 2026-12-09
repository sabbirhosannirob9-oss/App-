package com.college.portal.ui

import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import com.college.portal.data.SupabaseRepository
import org.json.JSONObject

/** OTP-free signup. A database trigger creates the pending student row from auth metadata. */
class StudentRegistrationActivity : PortalActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val body = page("New Student Registration")
        body.addView(Ui.text(this, "ফুলবাড়ীয়া কলেজ, ময়মনসিংহ", 21f, true))
        body.addView(Ui.text(this, "Submit your details. Your account will remain pending until the college admin approves it."))

        val labels = listOf("Full Name", "Student ID / Roll", "Email", "Phone", "Password", "Class Year", "Group", "Department", "Academic Year", "Session", "Branch")
        val fields = linkedMapOf<String, EditText>()
        labels.forEach { label ->
            val input = Ui.field(this, label)
            if (label == "Email") input.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            if (label == "Phone") input.inputType = InputType.TYPE_CLASS_PHONE
            if (label == "Password") input.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            body.addView(input)
            fields[label] = input
        }
        body.addView(Ui.text(this, "No OTP is used. Admin approval is required before student-only features become available."))
        body.addView(Ui.button(this, "Submit Registration") {
            val values = fields.mapValues { it.value.text.toString().trim() }
            val name = values["Full Name"].orEmpty()
            val roll = values["Student ID / Roll"].orEmpty()
            val email = values["Email"].orEmpty()
            val password = fields["Password"]?.text?.toString().orEmpty()
            if (name.isBlank() || roll.isBlank() || email.isBlank() || password.length < 6) {
                Ui.toast(this, "Name, Student ID, Email and a 6-character password are required.")
                return@button
            }
            val metadata = JSONObject()
                .put("full_name", name).put("student_id", roll)
                .put("phone", values["Phone"]).put("class_year", values["Class Year"])
                .put("group_name", values["Group"]).put("department", values["Department"])
                .put("academic_year", values["Academic Year"]).put("session", values["Session"])
                .put("branch", values["Branch"])
            SupabaseRepository().register(email, password, metadata) { result ->
                runOnUiThread {
                    result.onSuccess {
                        Ui.toast(this, "Registration submitted. Your request is pending admin approval.")
                        finish()
                    }.onFailure { Ui.toast(this, it.message ?: "Registration failed") }
                }
            }
        })
    }
}
