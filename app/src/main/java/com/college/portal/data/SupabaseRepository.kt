package com.college.portal.data

import com.college.portal.Constants
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

/** Minimal Supabase REST/Auth client. Replace project URL and anon key in Constants before release. */
class SupabaseRepository {
 private val client=OkHttpClient(); private val json="application/json; charset=utf-8".toMediaType()
 private fun request(path:String, token:String?=null, method:String="GET", body:String?=null): Request {
  val b=Request.Builder().url(Constants.SUPABASE_URL.trimEnd('/')+path).addHeader("apikey",Constants.SUPABASE_ANON_KEY).addHeader("Accept","application/json")
  if(token!=null) b.addHeader("Authorization","Bearer $token") else b.addHeader("Authorization","Bearer ${Constants.SUPABASE_ANON_KEY}")
  when(method){"POST"->b.post((body?:"{}").toRequestBody(json));"PATCH"->b.patch((body?:"{}").toRequestBody(json));"DELETE"->b.delete()}
  if(body!=null) b.addHeader("Content-Type","application/json")
  return b.build()
 }
 fun signIn(email:String,password:String,callback:(Result<JSONObject>)->Unit) = execute(request("/auth/v1/token?grant_type=password",method="POST",body=JSONObject().put("email",email).put("password",password).toString()),callback)
 fun register(email:String,password:String,metadata:JSONObject,callback:(Result<JSONObject>)->Unit) = execute(request("/auth/v1/signup",method="POST",body=JSONObject().put("email",email).put("password",password).put("data",metadata).toString()),callback)
 fun insert(table:String, payload:JSONObject, token:String, callback:(Result<String>)->Unit) = executeText(request("/rest/v1/$table",token,"POST",payload.toString()),callback)
 fun select(table:String, query:String, token:String?, callback:(Result<String>)->Unit) = executeText(request("/rest/v1/$table?$query",token),callback)
 fun update(table:String, query:String, payload:JSONObject, token:String, callback:(Result<String>)->Unit) = executeText(request("/rest/v1/$table?$query",token,"PATCH",payload.toString()),callback)
 private fun execute(req:Request, cb:(Result<JSONObject>)->Unit){ client.newCall(req).enqueue(object:Callback{override fun onFailure(c:Call,e:IOException)=cb(Result.failure(e));override fun onResponse(c:Call,r:Response){r.use{val s=it.body?.string().orEmpty();if(it.isSuccessful)cb(runCatching{JSONObject(s)}) else cb(Result.failure(IOException(s.ifBlank{"HTTP ${it.code}"})))}}}) }
 private fun executeText(req:Request, cb:(Result<String>)->Unit){client.newCall(req).enqueue(object:Callback{override fun onFailure(c:Call,e:IOException)=cb(Result.failure(e));override fun onResponse(c:Call,r:Response){r.use{val s=it.body?.string().orEmpty();if(it.isSuccessful)cb(Result.success(s)) else cb(Result.failure(IOException(s.ifBlank{"HTTP ${it.code}"})))}}})}
}
