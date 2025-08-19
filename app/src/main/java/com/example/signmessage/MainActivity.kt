package com.example.signmessage

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import xyz.metakeep.sdk.AppContext
import xyz.metakeep.sdk.MetaKeep
import xyz.metakeep.sdk.Callback

class MainActivity : AppCompatActivity() {
    
    private lateinit var messageEditText: EditText
    private lateinit var reasonEditText: EditText
    private lateinit var signButton: Button
    private lateinit var resultTextView: TextView
    private lateinit var metakeepSDK: MetaKeep
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initializeViews()
        initializeMetaKeepSDK()
        setupClickListeners()
    }
    
    private fun initializeViews() {
        messageEditText = findViewById(R.id.messageEditText)
        reasonEditText = findViewById(R.id.reasonEditText)
        signButton = findViewById(R.id.signButton)
        resultTextView = findViewById(R.id.resultTextView)
        
        messageEditText.setText("Hello World")
        reasonEditText.setText("Testing MetaKeep SDK")
    }
    
    private fun initializeMetaKeepSDK() {
        try {
            metakeepSDK = MetaKeep(
                appId = "a071e2fe-54b8-41f2-8082-137e2073085e",
                appContext = AppContext(this)
            )
        } catch (e: Exception) {
            Toast.makeText(this, "Failed to initialize MetaKeep SDK", Toast.LENGTH_LONG).show()
        }
    }
    
    private fun setupClickListeners() {
        signButton.setOnClickListener {
            val message = messageEditText.text.toString()
            val reason = reasonEditText.text.toString()
            
            if (message.isNotEmpty() && reason.isNotEmpty()) {
                signMessage(message, reason)
            } else {
                Toast.makeText(this, "Please enter both message and reason", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun signMessage(message: String, reason: String) {
        val callback = Callback(
            onSuccess = { response ->
                runOnUiThread {
                    resultTextView.text = "Success!\n$response"
                    Toast.makeText(this, "Message signed successfully!", Toast.LENGTH_SHORT).show()
                }
            },
            onFailure = { error ->
                runOnUiThread {
                    resultTextView.text = "Failed!\n$error"
                    Toast.makeText(this, "Signing failed", Toast.LENGTH_LONG).show()
                }
            }
        )
        
        metakeepSDK.signMessage(message, reason, callback)
    }
}
