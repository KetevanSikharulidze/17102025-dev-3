package com.example.a17102025_dev_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import com.example.a17102025_dev_3.databinding.FragmentThirdBinding

class ThirdFragment : Fragment() {

    lateinit var _binding : FragmentThirdBinding
    private val binding get() = _binding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentThirdBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

//        binding.apply {
//
//        }
        thirdFragmentButton.setOnClickListener {
            replaceFragment(FourthFragment())
        }
    }

    fun replaceFragment(f:Fragment){
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, f).commit()
    }

    companion object {

        @JvmStatic
        fun newInstance() = ThirdFragment()
    }
}