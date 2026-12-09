package com.college.portal.ui

import android.content.Context
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

object Ui {
 const val NAVY=0xFF102D4F.toInt(); const val BG=0xFFF2F5F9.toInt()
 fun text(c:Context,s:String,size:Float=15f,bold:Boolean=false):TextView=TextView(c).apply{ text=s;textSize=size;setTextColor(0xFF172536.toInt());if(bold)setTypeface(null,1);setPadding(2,5,2,5) }
 fun card(c:Context):MaterialCardView=MaterialCardView(c).apply{ radius=18f;cardElevation=2f;strokeWidth=1;strokeColor=0xFFDCE4EC.toInt();setCardBackgroundColor(Color.WHITE);useCompatPadding=true }
 fun button(c:Context,s:String,action:()->Unit):Button=Button(c).apply{text=s;setOnClickListener{action()}}
 fun field(c:Context,hint:String):EditText=EditText(c).apply{this.hint=hint;setSingleLine(true);setPadding(18,10,18,10);background=android.graphics.drawable.GradientDrawable().apply{setColor(0xFFF8FAFC.toInt());cornerRadius=28f;setStroke(1,0xFFDCE4EC.toInt())}}
 fun column(c:Context):LinearLayout=LinearLayout(c).apply{orientation=LinearLayout.VERTICAL;setPadding(18,14,18,18);setBackgroundColor(BG)}
 fun header(c:Context,title:String):TextView=text(c,title,20f,true).apply{setTextColor(Color.WHITE);setPadding(20,22,20,22);setBackgroundColor(NAVY)}
 fun toast(c:Context,msg:String)=Toast.makeText(c,msg,Toast.LENGTH_LONG).show()
}
abstract class PortalActivity:AppCompatActivity(){ fun page(title:String):LinearLayout { val root=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setBackgroundColor(Ui.BG)};root.addView(Ui.header(this,title));val scroll=ScrollView(this);val body=Ui.column(this);scroll.addView(body);root.addView(scroll,LinearLayout.LayoutParams(-1,0,1f));setContentView(root);return body } }
