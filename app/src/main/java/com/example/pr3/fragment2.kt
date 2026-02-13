package com.example.pr3

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class Fragment2 : Fragment() {

    private lateinit var info: TextView
    private lateinit var ivCat: ImageView

    private lateinit var mCatDescriptions: Array<String>

    private val catImages = intArrayOf(
        R.drawable.cat_yellow,
        R.drawable.cat_red,
        R.drawable.cat_blue,
        R.drawable.cat_yellow
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment2, container, false)

        info = view.findViewById(R.id.textView1)
        ivCat = view.findViewById(R.id.imageView1)

        mCatDescriptions = resources.getStringArray(R.array.cats)

        info.text = mCatDescriptions[0]
        ivCat.setImageResource(catImages[0])

        return view
    }

    fun setDescription(buttonIndex: Int){
        when (buttonIndex){
            1 -> {
                info.text = mCatDescriptions[1]
                ivCat.setImageResource(catImages[1])
            }
            2 -> {
                info.text = mCatDescriptions[2]
                ivCat.setImageResource(catImages[2])
            }
            3 -> {
                info.text = mCatDescriptions[3]
                ivCat.setImageResource(catImages[3])
            }
            else -> {
                info.text = mCatDescriptions[0]
                ivCat.setImageResource(catImages[0])
            }
        }
    }
}