package com.college.portal.ui

import android.os.Bundle

class InformationActivity : PortalActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val b = page("Information & Help Center")
        b.addView(
            Ui.text(
                this,
                """
                Fulbariya College, Mymensingh
                College Road, Fulbaria, Mymensingh 2216
                EIIN: 111516 • NU: 5215
                Established: 15 August 1972
                """.trimIndent()
            )
        )
    }
}
