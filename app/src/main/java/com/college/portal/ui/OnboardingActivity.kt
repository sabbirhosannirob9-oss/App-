package com.college.portal.ui
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class OnboardingActivity:AppCompatActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
 val root=LinearLayout(this).apply{orientation=1;gravity=Gravity.CENTER_HORIZONTAL;setPadding(22,24,22,24);setBackgroundColor(0xFFF2F5F9.toInt())}
 val campus=MaterialCardView(this).apply{radius=22f;cardElevation=3f;setCardBackgroundColor(0xFFDCE8F1.toInt())};val hero=LinearLayout(this).apply{orientation=1;gravity=Gravity.CENTER;setPadding(18,55,18,55)}
 hero.addView(TextView(this).apply{text="◉";textSize=58f;setTextColor(0xFF102D4F.toInt())});hero.addView(TextView(this).apply{text="FULBARIYA COLLEGE";textSize=21f;setTypeface(null,1);setTextColor(0xFF102D4F.toInt())});hero.addView(TextView(this).apply{text="Mymensingh • Established 1972";textSize=13f;setTextColor(0xFF42566B.toInt())});campus.addView(hero);root.addView(campus,LinearLayout.LayoutParams(-1,0,1.4f))
 root.addView(TextView(this).apply{text="ফুলবাড়ীয়া কলেজ, ময়মনসিংহ";textSize=23f;setTypeface(null,1);gravity=Gravity.CENTER;setTextColor(0xFF102D4F.toInt());setPadding(0,22,0,2)});root.addView(TextView(this).apply{text="Fulbariya College, Mymensingh";textSize=15f;gravity=Gravity.CENTER;setTextColor(0xFF657487.toInt())})
 val student=Button(this).apply{text="Student & Guest Portal";setOnClickListener{startActivity(Intent(this@OnboardingActivity,LoginActivity::class.java))}};root.addView(student,LinearLayout.LayoutParams(-1,-2).apply{topMargin=24});root.addView(Button(this).apply{text="Admin Control Portal";setOnClickListener{startActivity(Intent(this@OnboardingActivity,LoginActivity::class.java).putExtra("mode","admin"))}},LinearLayout.LayoutParams(-1,-2).apply{topMargin=8});setContentView(root)
}}
