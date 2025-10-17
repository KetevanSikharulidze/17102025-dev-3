package com.example.a17102025_dev_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.navigation.Navigation

class FirstFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        return inflater.inflate(R.layout.fragment_first, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val editText = view.findViewById<EditText>(R.id.editTextInput)
        val button = view.findViewById<Button>(R.id.nextButtonID)

        val controller = Navigation.findNavController(requireView())
        button.setOnClickListener {
            val text = editText.text.toString()
            controller.navigate(FirstFragmentDirections.actionFirstFragmentToSecondFragment(text))
        }
    }

    companion object {

        @JvmStatic
        fun newInstance() = FirstFragment()
    }
}