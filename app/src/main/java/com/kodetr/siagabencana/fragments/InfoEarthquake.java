package com.kodetr.siagabencana.fragments;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.design.widget.BottomSheetDialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

import com.kodetr.siagabencana.InformationActivity;
import com.kodetr.siagabencana.R;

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

        Intent intent = new Intent(getContext(), InformationActivity.class);

        RelativeLayout rlprabencana = view.findViewById(R.id.rlprabencana);
        rlprabencana.setOnClickListener(view1 -> {
            intent.putExtra("id", 1);
            startActivity(intent);

        });

        RelativeLayout rlpasca_bencana = view.findViewById(R.id.rlsaat_bencana);
        rlpasca_bencana.setOnClickListener(view1 -> {
            intent.putExtra("id", 2);
            startActivity(intent);
        });

        RelativeLayout rlsaat_bencana = view.findViewById(R.id.rlpasca_bencana);
        rlsaat_bencana.setOnClickListener(view1 -> {
            intent.putExtra("id", 3);
            startActivity(intent);
        });


        return view;
    }
}