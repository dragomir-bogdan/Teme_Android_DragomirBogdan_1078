package com.example.seminar6;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class Fragment2 extends Fragment {

    private TextView tvTextPrimit;

    public Fragment2() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_2, container, false);

        tvTextPrimit = view.findViewById(R.id.tv_text_primit_1078_Dragomir);

        if (getArguments() != null) {
            String textPrimit = getArguments().getString("KEY");
            if (textPrimit != null) {
                tvTextPrimit.setText(textPrimit);
            }
        }

        return view;
    }
}