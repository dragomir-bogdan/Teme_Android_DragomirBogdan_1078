package com.example.seminar5;


import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvDrone;
    private Button btnAdauga;
    private List<Drona> listaDrone;
    private ArrayAdapter<Drona> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvDrone = findViewById(R.id.lv_drone_1078_Dragomir);
        btnAdauga = findViewById(R.id.btn_adauga_1078_Dragomir);

        listaDrone = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaDrone);
        lvDrone.setAdapter(adapter);

        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK) {
                            Intent data = result.getData();
                            if (data != null && data.getExtras() != null) {
                                Drona drona = data.getExtras().getParcelable("EXTRA_DRONA");
                                if (drona != null) {
                                    listaDrone.add(drona);
                                    adapter.notifyDataSetChanged();
                                }
                            }
                        }
                    }
                });

        btnAdauga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AdaugaDronaActivity.class);
                launcher.launch(intent);
            }
        });

        lvDrone.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Drona dronaSelectata = listaDrone.get(position);
                Intent intent = new Intent(MainActivity.this, DetaliiDronaActivity.class);
                intent.putExtra("EXTRA_DRONA_SELECTATA", dronaSelectata);
                startActivity(intent);
            }
        });

        lvDrone.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle(R.string.titlu_dialog_stergere);
                builder.setMessage(R.string.msg_dialog_stergere);

                builder.setPositiveButton(R.string.btn_da, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        listaDrone.remove(position);
                        adapter.notifyDataSetChanged();
                    }
                });

                builder.setNegativeButton(R.string.btn_nu, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                AlertDialog dialog = builder.create();
                dialog.show();
                return true;
            }
        });
    }
}