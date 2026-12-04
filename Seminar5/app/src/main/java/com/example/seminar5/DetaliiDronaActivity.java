package com.example.seminar5;


import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetaliiDronaActivity extends AppCompatActivity {

    private TextView tvElementSelectat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalii_drona);

        tvElementSelectat = findViewById(R.id.tv_element_selectat_1078_Dragomir);

        if (getIntent() != null && getIntent().hasExtra("EXTRA_DRONA_SELECTATA")) {
            Drona drona = getIntent().getParcelableExtra("EXTRA_DRONA_SELECTATA");
            if (drona != null) {
                tvElementSelectat.setText(drona.toString());
            }
        }
    }
}