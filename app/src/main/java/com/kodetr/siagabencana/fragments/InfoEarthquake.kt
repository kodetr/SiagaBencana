package com.kodetr.siagabencana.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.support.design.widget.BottomSheetDialogFragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import com.kodetr.siagabencana.InformationActivity

import com.kodetr.siagabencana.R

/**
 * Created by kodetr on 01/04/19.
 */
class InfoEarthquake : BottomSheetDialogFragment() {

    @SuppressLint("SetTextI18n")
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_infoearhquake, container)

        val intent = Intent(context, InformationActivity::class.java)

        view.findViewById<RelativeLayout>(R.id.rlprabencana).setOnClickListener {
            intent.putExtra("list", 0)
            startActivity(intent)
        }

        view.findViewById<RelativeLayout>(R.id.rlsaat_bencana).setOnClickListener {
            intent.putExtra("list", 1)
            startActivity(intent)
        }

        view.findViewById<RelativeLayout>(R.id.rlpasca_bencana).setOnClickListener {
            intent.putExtra("list", 2)
            startActivity(intent)
        }
        return view
    }
}