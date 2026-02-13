package com.example.pr3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager

class MainActivity : AppCompatActivity(), Fragment1.OnSelectedButtonListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fragment1 = supportFragmentManager.findFragmentById(R.id.fragment1) as? Fragment1
        fragment1?.setOnSelectedButtonListener(this)
    }

    override fun onButtonSelected(buttonIndex: Int) {
        val fragmentManager: FragmentManager = supportFragmentManager

        val fragment2 = fragmentManager.findFragmentById(R.id.fragment2) as? Fragment2

        fragment2?.setDescription(buttonIndex)
    }
}