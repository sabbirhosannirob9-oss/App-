package com.college.portal.util

object MediaUrlResolver { fun resolve(url: String?): String? = url?.trim()?.takeIf { it.startsWith("https://") || it.startsWith("http://") } }
