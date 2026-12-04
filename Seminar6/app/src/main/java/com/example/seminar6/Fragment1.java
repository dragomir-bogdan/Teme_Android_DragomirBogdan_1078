package com.example.seminar6;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class Fragment1 extends Fragment {

    private EditText etText;
    private Button btnTrimite;

    public Fragment1() {
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_1, container, false);

        etText = view.findViewById(R.id.et_text_1078_Dragomir);
        btnTrimite = view.findViewById(R.id.btn_trimite_1078_Dragomir);

        btnTrimite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textIntrodus = etText.getText().toString();

                Toast.makeText(getContext(), "Ati scris: " + textIntrodus, Toast.LENGTH_SHORT).show();

                Bundle result = new Bundle();
                result.putString("KEY", textIntrodus);

                getParentFragmentManager().setFragmentResult("FLAG", result);
                getParentFragmentManager().popBackStack();
            }
        });

        return view;
    }
}