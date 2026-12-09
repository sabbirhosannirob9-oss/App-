package com.college.portal.ui
import android.os.Bundle
import android.widget.*
class DirectoryActivity:PortalActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val b=page("Campus Directory");b.addView(Ui.field(this,"Search by Name or Department"));listOf("Teachers / শিক্ষকবৃন্দ","BNCC Cadet","Rover Scout").forEach{b.addView(Ui.button(this,it){})};listOf("Professor Md. Shafuddin • Principal & Dept. of Physics","Dr. Rafiqul Islam • Associate Professor, Chemistry","Cadet Sergeant • BNCC Platoon Leader","Rover Mate • Scout Unit Leader").forEach{val c=Ui.card(this);c.addView(Ui.text(this,it,16f,true));b.addView(c)}}}
