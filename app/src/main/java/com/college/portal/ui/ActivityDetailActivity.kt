package com.college.portal.ui
import android.os.Bundle
class ActivityDetailActivity:PortalActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val b=page(intent.getStringExtra("title")?:"Details");b.addView(Ui.text(this,intent.getStringExtra("description")?:"College activity details will appear here."))}}
