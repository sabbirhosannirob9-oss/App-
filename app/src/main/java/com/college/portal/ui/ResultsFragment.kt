package com.college.portal.ui

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView

class ResultsFragment : Fragment() {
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
            text = "Academic Results"
            textSize = 22f
            setTypeface(null, 1)
            setTextColor(0xFF102D4F.toInt())
            setPadding(4, 10, 4, 18)
        })

        val lines = """
            Exam / Marksheet Selector
            GPA 5.00   Total 924/1100   PASSED
            Bangla 93 A+
            English 88 A+
            Physics 90 A+
            Chemistry 82 A
            Higher Math 91 A+
            Download Marksheet (PDF)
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
