package com.example.pr3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class Fragment1: Fragment(){

    interface OnSelectedButtonListener {
        fun onButtonSelected(buttonIndex: Int)
    }

    private var listener: OnSelectedButtonListener? = null

    fun setOnSelectedButtonListener(listener: OnSelectedButtonListener){
        this.listener = listener
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment1,container,false)

        val button1 = view.findViewById<Button>(R.id.button1)
        val button2 = view.findViewById<Button>(R.id.button2)
        val button3 = view.findViewById<Button>(R.id.button3)

        button1.setOnClickListener {
            onButtonClick(1)
        }

        button2.setOnClickListener {
            onButtonClick(2)
        }

        button3.setOnClickListener {
            onButtonClick(3)
        }

        return view
    }

    private fun onButtonClick(buttonIndex: Int){
        listener?.onButtonSelected(buttonIndex)
    }
}