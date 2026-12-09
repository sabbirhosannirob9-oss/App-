package com.college.portal.util

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import java.io.File
import java.io.FileOutputStream

object MarksheetPdfGenerator {
 fun generate(context: Context, studentName: String, studentId: String, rows: List<Pair<String,String>>): File {
  val doc = PdfDocument(); val page = doc.startPage(PdfDocument.PageInfo.Builder(595,842,1).create()); val p=Paint().apply { textSize=18f; color=android.graphics.Color.BLACK }
  page.canvas.drawText("Fulbariya College, Mymensingh", 45f, 55f, p); p.textSize=12f; page.canvas.drawText("Academic Marksheet",45f,82f,p); page.canvas.drawText("Name: $studentName   Student ID: $studentId",45f,120f,p)
  var y=165f; rows.forEach { (s,m) -> page.canvas.drawText("$s  ................................  $m",45f,y,p); y+=28f }; doc.finishPage(page)
  val dir=context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: context.filesDir; val file=File(dir,"Fulbariya_Marksheet.pdf"); FileOutputStream(file).use { doc.writeTo(it) }; doc.close(); return file
 }
}
