package com.college.portal.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView

class NoticesFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val c = requireContext()
        val root = LinearLayout(c).apply {
            orientation = 1
            setPadding(16, 18, 16, 16)
            setBackgroundColor(0xFFF2F5F9.toInt())
        }

        root.addView(TextView(c).apply {
            text = "Campus Notices"
            textSize = 22f
            setTypeface(null, 1)
            setTextColor(0xFF102D4F.toInt())
            setPadding(4, 10, 4, 18)
        })

        val lines = """
            All     Exam     Admission     Holiday
            HSC Test Exam Routine
            Class Suspension Notice
            College Magazine Submission
        """.trimIndent().lines()

        lines.forEach { line ->
            val card = MaterialCardView(c).apply {
                radius = 16f
                cardElevation = 2f
                strokeWidth = 1
                strokeColor = 0xFFDCE4EC.toInt()
                setCardBackgroundColor(-1)
                useCompatPadding = true
            }
            card.addView(TextView(c).apply {
                text = line
                textSize = 15f
                setTextColor(0xFF172536.toInt())
                setPadding(16, 15, 16, 15)
            })
            root.addView(card, LinearLayout.LayoutParams(-1, -2).apply {
                bottomMargin = 9
            })
        }

        return ScrollView(c).apply { addView(root) }
    }
}
