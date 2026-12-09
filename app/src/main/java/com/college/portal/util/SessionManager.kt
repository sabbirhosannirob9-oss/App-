package com.college.portal.util

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("college_session", Context.MODE_PRIVATE)
    var accessToken: String? get() = prefs.getString("access_token", null); set(v) { prefs.edit().putString("access_token", v).apply() }
    var refreshToken: String? get() = prefs.getString("refresh_token", null); set(v) { prefs.edit().putString("refresh_token", v).apply() }
    var userId: String? get() = prefs.getString("user_id", null); set(v) { prefs.edit().putString("user_id", v).apply() }
    var role: String get() = prefs.getString("role", "guest") ?: "guest"; set(v) { prefs.edit().putString("role", v).apply() }
    fun clear() = prefs.edit().clear().apply()
    fun isSignedIn() = !accessToken.isNullOrBlank()
}
