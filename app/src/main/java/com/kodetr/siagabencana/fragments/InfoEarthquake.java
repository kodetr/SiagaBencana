package com.kodetr.siagabencana.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.design.widget.BottomSheetDialogFragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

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

        Locationearthquake ml = new Locationearthquake();

        String[] tgl = ml.getTanggal().split("-");
        ((TextView) view.findViewById(R.id.tvTanggal)).setText(tgl[0] + " " + tgl[1] + " " + tgl[2]);
        ((TextView) view.findViewById(R.id.tvJam)).setText(ml.getJam());

        String[] magnitudo = ml.getMagnitude().split(" ");
        ((TextView) view.findViewById(R.id.tvMagnitudo)).setText(magnitudo[0]);

        ((TextView) view.findViewById(R.id.tvKedalaman)).setText(ml.getKedalaman());
        ((TextView) view.findViewById(R.id.tvLintangBujur)).setText(ml.getLintang() + " " + ml.getBujur());
        ((TextView) view.findViewById(R.id.tvWilayah1)).setText(ml.getWilayah1());
        ((TextView) view.findViewById(R.id.tvPotensi)).setText(ml.getPotensi());

        return view;
    }
}