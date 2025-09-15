package com.tiximax.banksms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.Telephony
import android.telephony.SmsMessage
import android.util.Log
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class SmsReceiver : BroadcastReceiver() {

//    private val client = OkHttpClient()
    object HttpClient {
        val instance: OkHttpClient by lazy {
            OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .readTimeout(10, TimeUnit.SECONDS)
                .build()
        }
    }

    private val client = HttpClient.instance
    // 🔹 Hàm gửi SMS lên Cloudflare (chạy trong thread riêng)
    private fun sendToCloudflare(smsBody: String, sender: String) {
        Thread {
            try {
                val json = JSONObject().apply {
                    put("sms", smsBody)
                    put("sender", sender)
                }

                val requestBody = json.toString().toRequestBody("application/json".toMediaType())

                val request = Request.Builder()
                    .url("https://bank-sms.hidden-sunset-f690.workers.dev/") //
                    .post(requestBody)
                    .build()

                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        Log.e("BankSMS", "❌ Lỗi gửi SMS lên Cloudflare: ${response.code}")
                    } else {
                        Log.d("BankSMS", "✅ Đã gửi SMS: ${response.body?.string()}")
                    }
                }
            } catch (e: Exception) {
                Log.e("BankSMS", "🚨 Exception khi gửi SMS", e)
            }
        }.start()
    }

    override fun onReceive(context: Context?, intent: Intent?) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION == intent?.action) {
            val bundle: Bundle? = intent.extras
            val pdus = bundle?.get("pdus") as? Array<*>
            pdus?.forEach {
                val msg = SmsMessage.createFromPdu(it as ByteArray)
                val sender = msg.displayOriginatingAddress ?: "Unknown"
                val body = msg.messageBody ?: ""

                val message = "📩 SMS từ $sender: $body"
                Log.d("BankSMS", message)

                // 🔹 Gửi tin nhắn lên Cloudflare
                sendToCloudflare(body, sender)
            }
        }
    }
}