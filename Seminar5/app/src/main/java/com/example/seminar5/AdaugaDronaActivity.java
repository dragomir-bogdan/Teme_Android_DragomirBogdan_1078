package com.example.seminar5;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AdaugaDronaActivity extends AppCompatActivity {

    private EditText etModel;
    private EditText etAutonomie;
    private Switch swGps;
    private Spinner spCategorie;
    private DatePicker dpExpirare;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_drona);

        etModel = findViewById(R.id.et_model_1078_Dragomir);
        etAutonomie = findViewById(R.id.et_autonomie_1078_Dragomir);
        swGps = findViewById(R.id.sw_gps_1078_Dragomir);
        spCategorie = findViewById(R.id.sp_categorie_1078_Dragomir);
        dpExpirare = findViewById(R.id.dp_expirare_1078_Dragomir);
        btnSalveaza = findViewById(R.id.btn_salveaza_1078_Dragomir);

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String model = etModel.getText().toString();
                String autonomieStr = etAutonomie.getText().toString();

                if (model.isEmpty() || autonomieStr.isEmpty()) {
                    Toast.makeText(AdaugaDronaActivity.this, getString(R.string.err_campuri), Toast.LENGTH_SHORT).show();
                    return;
                }

                int autonomie = Integer.parseInt(autonomieStr);
                boolean areGps = swGps.isChecked();
                String categorie = spCategorie.getSelectedItem().toString();

                int zi = dpExpirare.getDayOfMonth();
                int luna = dpExpirare.getMonth() + 1;
                int an = dpExpirare.getYear();
                String dataExpirare = zi + "." + luna + "." + an;

                Drona drona = new Drona(model, autonomie, areGps, categorie, dataExpirare);

                Bundle bundle = new Bundle();
                bundle.putParcelable("EXTRA_DRONA", drona);

                Intent resultIntent = new Intent();
                resultIntent.putExtras(bundle);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}