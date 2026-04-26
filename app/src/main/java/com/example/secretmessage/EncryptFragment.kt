package com.example.secretmessage
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
class EncryptFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_encrypt, container, false)
        // Достаем текст, который прислал MessageFragment
        val message = arguments?.getString("message") ?: "No message"
        // Переворачиваем текст
        val encryptedMessage = message.reversed()
        // Выводим в TextView
        val encryptedView = view.findViewById<TextView>(R.id.encrypted_message)
        encryptedView.text = encryptedMessage
        return view
    }
}