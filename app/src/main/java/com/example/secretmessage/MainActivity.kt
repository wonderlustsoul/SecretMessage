package com.example.secretmessage
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Эта строка просто загружает твой xml
        setContentView(R.layout.activity_main)
    }
}