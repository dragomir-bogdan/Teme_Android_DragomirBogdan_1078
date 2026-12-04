package com.example.seminar2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnAct2;
    private Button btnAct3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.v("TAG", "onCreate apelat");

        btnAct2 = findViewById(R.id.btn_deschide_act2_1078_Dragomir);
        btnAct3 = findViewById(R.id.btn_deschide_act3_1078_Dragomir);

        btnAct2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("Mesaj", "Salut din MainActivity!");
                startActivity(intent);
            }
        });

        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK) {
                            Intent data = result.getData();
                            if (data != null) {
                                String mesajPrimit = data.getStringExtra("Raspuns");
                                Toast.makeText(MainActivity.this, mesajPrimit, Toast.LENGTH_LONG).show();
                            }
                        }
                    }
                });

        btnAct3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                launcher.launch(intent);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.i("TAG", "onStart apelat");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("TAG", "onResume apelat");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.w("TAG", "onPause apelat");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.e("TAG", "onStop apelat");
    }
}