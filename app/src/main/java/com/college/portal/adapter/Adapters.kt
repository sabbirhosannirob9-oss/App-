package com.college.portal.adapter

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SimpleTextAdapter(private val items:List<String>):RecyclerView.Adapter<SimpleTextAdapter.Holder>(){
 class Holder(val text:TextView):RecyclerView.ViewHolder(text)
 override fun onCreateViewHolder(parent:ViewGroup,viewType:Int)=Holder(TextView(parent.context).apply{setPadding(24,20,24,20);textSize=16f})
 override fun getItemCount()=items.size
 override fun onBindViewHolder(holder:Holder,position:Int){holder.text.text=items[position]}
}
