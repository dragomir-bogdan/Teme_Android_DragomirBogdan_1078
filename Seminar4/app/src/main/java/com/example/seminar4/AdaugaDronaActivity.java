package com.example.seminar4;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AdaugaDronaActivity extends AppCompatActivity {

    private EditText etModel;
    private EditText etAutonomie;
    private RadioGroup rgCategorie;
    private Spinner spCamera;
    private Switch swGps;
    private RatingBar rbRating;
    private CheckBox cbBaterie;
    private CheckBox cbElice;
    private CheckBox cbGeanta;
    private Button btnSalveaza;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga_drona);

        etModel = findViewById(R.id.et_model_1078_Dragomir);
        etAutonomie = findViewById(R.id.et_autonomie_1078_Dragomir);
        rgCategorie = findViewById(R.id.rg_categorie_1078_Dragomir);
        spCamera = findViewById(R.id.sp_camera_1078_Dragomir);
        swGps = findViewById(R.id.sw_gps_1078_Dragomir);
        rbRating = findViewById(R.id.rb_rating_1078_Dragomir);
        cbBaterie = findViewById(R.id.cb_baterie_1078_Dragomir);
        cbElice = findViewById(R.id.cb_elice_1078_Dragomir);
        cbGeanta = findViewById(R.id.cb_geanta_1078_Dragomir);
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

                int selectedId = rgCategorie.getCheckedRadioButtonId();
                RadioButton rbSelectat = findViewById(selectedId);
                String categorie = rbSelectat.getText().toString();

                String rezolutie = spCamera.getSelectedItem().toString();
                boolean areGps = swGps.isChecked();
                float rating = rbRating.getRating();

                List<String> accesorii = new ArrayList<>();
                if (cbBaterie.isChecked()) {
                    accesorii.add(cbBaterie.getText().toString());
                }
                if (cbElice.isChecked()) {
                    accesorii.add(cbElice.getText().toString());
                }
                if (cbGeanta.isChecked()) {
                    accesorii.add(cbGeanta.getText().toString());
                }

                Drona drona = new Drona(model, autonomie, categorie, rezolutie, areGps, rating, accesorii);

                Intent resultIntent = new Intent();
                resultIntent.putExtra("EXTRA_DRONA", drona);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}