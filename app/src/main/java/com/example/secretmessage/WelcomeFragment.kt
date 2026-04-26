package com.example.secretmessage
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.findNavController
class WelcomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // "Раздуваем" макет фрагмента
        val view = inflater.inflate(R.layout.fragment_welcome, container, false)
        // Находим кнопку по ID, который мы дали в fragment_welcome.xml
        val startButton = view.findViewById<Button>(R.id.start)
        // Вешаем слушатель нажатия
        startButton.setOnClickListener {
            // Даем команду контроллеру навигации перейти по стрелке (action)
            view.findNavController()
                .navigate(R.id.action_welcomeFragment_to_messageFragment)
        }
        return view
    }
}