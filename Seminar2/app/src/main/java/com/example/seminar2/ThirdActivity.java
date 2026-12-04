package com.example.seminar2;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText etMesaj;
    private Button btnTrimite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        etMesaj = findViewById(R.id.et_mesaj_raspuns_1078_Dragomir);
        btnTrimite = findViewById(R.id.btn_trimite_inapoi_1078_Dragomir);

        btnTrimite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = etMesaj.getText().toString();
                Intent resultIntent = new Intent();
                resultIntent.putExtra("Raspuns", text);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}