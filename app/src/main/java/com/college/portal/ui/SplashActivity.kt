package com.college.portal.ui
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.college.portal.util.SessionManager

class SplashActivity:AppCompatActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val s=SessionManager(this);startActivity(Intent(this,if(s.isSignedIn()) MainActivity::class.java else OnboardingActivity::class.java));finish()}}
