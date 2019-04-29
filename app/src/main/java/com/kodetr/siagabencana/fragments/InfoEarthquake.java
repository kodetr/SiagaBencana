package com.kodetr.siagabencana.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.design.widget.BottomSheetDialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.kodetr.siagabencana.R;
import com.kodetr.siagabencana.model.Locationearthquake;

/**
 * Created by kodetr on 01/04/19.
 */
public class InfoEarthquake extends BottomSheetDialogFragment {

    public InfoEarthquake() {

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("SetTextI18n")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_infoearhquake, container);
        RelativeLayout rlprabencana = view.findViewById(R.id.rlprabencana);
        rlprabencana.setOnClickListener(view1 -> {
            Toast.makeText(getContext(), "Test", Toast.LENGTH_SHORT).show();
        });


        return view;
    }
}