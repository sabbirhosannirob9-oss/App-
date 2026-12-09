package com.college.portal.ui
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.widget.LinearLayout

class MainActivity:AppCompatActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val root=LinearLayout(this).apply{orientation=1};val frame=android.widget.FrameLayout(this).apply{id=android.view.View.generateViewId()};val nav=BottomNavigationView(this).apply{inflateMenu(com.college.portal.R.menu.bottom_nav_menu);setOnItemSelectedListener{item->val f=when(item.itemId){com.college.portal.R.id.nav_schedule->ScheduleFragment();com.college.portal.R.id.nav_results->ResultsFragment();com.college.portal.R.id.nav_notices->NoticesFragment();com.college.portal.R.id.nav_profile->ProfileFragment();else->HomeFragment()};supportFragmentManager.commit{replace(frame.id,f)};true}};root.addView(frame,LinearLayout.LayoutParams(-1,0,1f));root.addView(nav);setContentView(root);supportFragmentManager.commit{replace(frame.id,HomeFragment())}}}
