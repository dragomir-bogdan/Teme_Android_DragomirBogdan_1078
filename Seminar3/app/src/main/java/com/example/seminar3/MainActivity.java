package com.example.seminar3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etText;
    private CheckBox cbConfirmare;
    private Button btnSchimba;
    private TextView tvColoana1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etText = findViewById(R.id.et_text_1078_Dragomir);
        cbConfirmare = findViewById(R.id.cb_confirmare_1078_Dragomir);
        btnSchimba = findViewById(R.id.btn_schimba_1078_Dragomir);
        tvColoana1 = findViewById(R.id.tv_coloana1_1078_Dragomir);

        btnSchimba.setEnabled(false);

        cbConfirmare.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                btnSchimba.setEnabled(isChecked);
            }
        });

        btnSchimba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String textIntrodus = etText.getText().toString();

                if (textIntrodus.isEmpty()) {
                    etText.setError(getString(R.string.err_camp_gol));
                    Toast.makeText(MainActivity.this, getString(R.string.err_camp_gol), Toast.LENGTH_SHORT).show();
                } else {
                    tvColoana1.setText(textIntrodus);
                    Toast.makeText(MainActivity.this, getString(R.string.msg_confirmare), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}