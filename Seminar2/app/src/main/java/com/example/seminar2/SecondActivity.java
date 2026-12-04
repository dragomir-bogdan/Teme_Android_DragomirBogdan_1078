package com.example.seminar2;



import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView tvMesaj;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvMesaj = findViewById(R.id.tv_mesaj_primit_1078_Dragomir);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String message = extras.getString("Mesaj");
            tvMesaj.setText(message);
        }
    }
}