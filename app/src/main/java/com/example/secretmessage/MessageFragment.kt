package com.example.secretmessage
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.findNavController
class MessageFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Загружаем макет
        val view = inflater.inflate(R.layout.fragment_message, container, false)
        // Находим кнопку и поле ввода
        val nextButton = view.findViewById<Button>(R.id.next)
        val messageView = view.findViewById<EditText>(R.id.message)
        nextButton.setOnClickListener {
            // 1. Получаем текст из поля ввода
            val messageText = messageView.text.toString()
            // 2. Создаем Bundle (чемоданчик) и кладем туда данные
            val bundle = Bundle()
            bundle.putString("message", messageText)
            // 3. Совершаем переход, передавая наш Bundle
            view.findNavController()
                .navigate(R.id.action_messageFragment_to_encryptFragment, bundle)
        }
        return view
    }
}