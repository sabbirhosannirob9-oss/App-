package com.college.portal.data

import com.college.portal.Constants
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import java.io.File
import java.io.IOException

class CloudinaryUploader {
 private val client=OkHttpClient()
 fun upload(file:File,folder:String,callback:(Result<String>)->Unit){
  val body=MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("upload_preset",Constants.CLOUDINARY_PRESET).addFormDataPart("folder",folder).addFormDataPart("file",file.name,RequestBody.create("application/octet-stream".toMediaTypeOrNull(),file)).build()
  val req=Request.Builder().url("https://api.cloudinary.com/v1_1/${Constants.CLOUDINARY_CLOUD}/image/upload").post(body).build()
  client.newCall(req).enqueue(object:Callback{override fun onFailure(call:Call,e:IOException)=callback(Result.failure(e));override fun onResponse(call:Call,response:Response){response.use{val raw=it.body?.string().orEmpty();if(it.isSuccessful){val url=org.json.JSONObject(raw).optString("secure_url");callback(Result.success(url))}else callback(Result.failure(IOException(raw)))}}})
 }
}
