package com.example.myapplication.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

object NetworkUtils {
    fun getBandwidthMbps(context: Context): Double {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val nw = cm.activeNetwork ?: return 0.0
        val actNw = cm.getNetworkCapabilities(nw) ?: return 0.0
        return actNw.linkDownstreamBandwidthKbps / 1000.0
    }
}
