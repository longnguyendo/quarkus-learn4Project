package com.tiximax.banksms
import android.content.IntentFilter
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import android.Manifest
import android.content.pm.PackageManager

class MainActivity : AppCompatActivity() {
    private lateinit var smsView: TextView
    private lateinit var smsReceiver: SmsReceiver

    companion object {
        private const val SMS_PERMISSION_CODE = 100
    }

    override fun onCreate(savedInstanceState: Bundle?, ) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        smsView = findViewById(R.id.smsView)

        // Khởi tạo receiver
        smsReceiver = SmsReceiver()

        // Kiểm tra quyền
        if (hasSmsPermission()) {
            registerSmsReceiver()
        } else {
            requestSmsPermission()
        }
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS)
//            != PackageManager.PERMISSION_GRANTED
//        ) {
//            ActivityCompat.requestPermissions(
//                this,
//                arrayOf(Manifest.permission.READ_SMS),
//                REQUEST_READ_SMS
//            )
//        } else {
//            readAllTechcombankSMS()
//        }
    }

//    override fun onRequestPermissionsResult(
//        requestCode: Int,
//        permissions: Array<out String>,
//        grantResults: IntArray
//    ) {
//        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
//        if (requestCode == REQUEST_READ_SMS && grantResults.isNotEmpty() &&
//            grantResults[0] == PackageManager.PERMISSION_GRANTED
//        ) {
//            readAllTechcombankSMS()
//        }
//    }

    // lay all techcombanksms
//    private fun readAllTechcombankSMS() {
//        val smsList = StringBuilder()
//        val uriSms: Uri = Uri.parse("content://sms/inbox")
//
//        try {
//            val cursor: Cursor? = contentResolver.query(
//                uriSms,
//                arrayOf("_id", "address", "date", "body"),
//                "address LIKE ?",
//                arrayOf("%TECHCOMBANK%"),
//                "date DESC"
//            )
//
//            cursor?.use {
//                val indexBody = cursor.getColumnIndex("body")
//                val indexAddress = cursor.getColumnIndex("address")
//
//                while (cursor.moveToNext()) {
//                    val address = cursor.getString(indexAddress)
//                    val body = cursor.getString(indexBody)
//
//                    smsList.append("From: $address\n$body\n\n")
//                }
//            }
//
//            smsView.text = smsList.toString()
//            Log.d("BankSMS", "All Techcombank SMS:\n$smsList")
//
//        } catch (e: Exception) {
//            Log.e("BankSMS", "Error reading SMS: ${e.message}")
//            smsView.text = "Error reading SMS: ${e.message}"
//        }
//    }

    private fun hasSmsPermission(): Boolean {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED
    }

    private fun requestSmsPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.RECEIVE_SMS, Manifest.permission.READ_SMS),
            SMS_PERMISSION_CODE
        )
    }

    private fun registerSmsReceiver() {
        val filter = IntentFilter("android.provider.Telephony.SMS_RECEIVED")
        registerReceiver(smsReceiver, filter)
    }


    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == SMS_PERMISSION_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                registerSmsReceiver()
            } else {
                smsView.text = "❌ Chưa được cấp quyền đọc SMS"
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(smsReceiver)
    }

    // http 2

    // HTTP day len server;
//    private val client = OkHttpClient()
//
//    private fun sendSmsToGoogleSheet(address: String, body: String) {
//        val url = "https://script.google.com/macros/s/XXXX/exec" // thay bằng link Apps Script của bạn
//        val json = JSONObject()
//        json.put("address", address)
//        json.put("body", body)
//
//        val requestBody = RequestBody.create(
//            "application/json; charset=utf-8".toMediaTypeOrNull(),
//            json.toString()
//        )
//
//        val request = Request.Builder()
//            .url(url)
//            .post(requestBody)
//            .build()
//
//        client.newCall(request).enqueue(object : Callback {
//            override fun onFailure(call: Call, e: IOException) {
//                Log.e("BankSMS", "Failed to send: ${e.message}")
//            }
//
//            override fun onResponse(call: Call, response: Response) {
//                Log.d("BankSMS", "Sent successfully: ${response.body?.string()}")
//            }
//        })
//    }
}
