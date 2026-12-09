package com.college.portal.util

import android.graphics.Bitmap
import com.google.zxing.BarcodeFormat
import com.google.zxing.MultiFormatWriter
import com.google.zxing.common.BitMatrix

object QrCodeGenerator { fun create(text: String, size: Int = 512): Bitmap { val matrix: BitMatrix = MultiFormatWriter().encode(text, BarcodeFormat.QR_CODE, size, size); val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888); for (x in 0 until size) for (y in 0 until size) bmp.setPixel(x, y, if (matrix[x,y]) 0xFF102D4F.toInt() else 0xFFFFFFFF.toInt()); return bmp } }
