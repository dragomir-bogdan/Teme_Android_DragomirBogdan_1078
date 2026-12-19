package com.example.seminar12;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper dbHelper;
    private ListView listViewPhones;
    private ArrayAdapter<Phone> adapter;
    private List<Phone> phoneList = new ArrayList<>();
    private int insertCounter = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        listViewPhones = findViewById(R.id.listViewPhones);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, phoneList);
        listViewPhones.setAdapter(adapter);


        if (dbHelper.getAllPhones().isEmpty()) {
            dbHelper.insertPhone("Samsung", 2023, 3500.0);
            dbHelper.insertPhone("iPhone", 2024, 5200.0);
            dbHelper.insertPhone("Xiaomi", 2020, 1800.0);
        }
        updateListView(dbHelper.getAllPhones());


        Button btnInsert = findViewById(R.id.btnInsert);
        btnInsert.setOnClickListener(v -> {
            insertCounter++;
            if (insertCounter % 2 == 0) {
                dbHelper.insertPhone("iPhone", 2022, 4100.0);
            } else {
                dbHelper.insertPhone("Samsung", 2021, 2200.0);
            }
            updateListView(dbHelper.getAllPhones());
        });


        Button btnSelectAll = findViewById(R.id.btnSelectAll);
        btnSelectAll.setOnClickListener(v -> updateListView(dbHelper.getAllPhones()));


        Button btnSelectByModel = findViewById(R.id.btnSelectByModel);
        btnSelectByModel.setOnClickListener(v -> updateListView(dbHelper.getPhonesByModel("Samsung")));


        Button btnSelectByYear = findViewById(R.id.btnSelectByYear);
        btnSelectByYear.setOnClickListener(v -> updateListView(dbHelper.getPhonesByYearRange(2021, 2024)));


        Button btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(v -> {
            dbHelper.deletePhonesCheaperThan(2500.0);
            updateListView(dbHelper.getAllPhones());
        });


        Button btnIncrement = findViewById(R.id.btnIncrement);
        btnIncrement.setOnClickListener(v -> {
            dbHelper.incrementYearByModelPrefix("i");
            updateListView(dbHelper.getAllPhones());
        });
    }

    private void updateListView(List<Phone> newList) {
        phoneList.clear();
        phoneList.addAll(newList);
        adapter.notifyDataSetChanged();
    }
}