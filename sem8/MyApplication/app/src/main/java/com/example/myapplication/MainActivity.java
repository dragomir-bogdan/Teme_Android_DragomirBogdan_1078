package com.example.myapplication;


import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    private ListView lvProduse;
    private final String URL_API = "https://mp4e6c5f0c7476682437.free.beeceptor.com/produse";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvProduse = findViewById(R.id.lv_produse_1078_Dragomir);
        descarcaSiAfiseaza();
    }

    private void descarcaSiAfiseaza() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String jsonText = downloadText(URL_API);
                    List<Produs> lista = parsareJsonClasic(jsonText);

                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            ArrayAdapter<Produs> adapter = new ArrayAdapter<>(
                                    MainActivity.this,
                                    android.R.layout.simple_list_item_1,
                                    lista
                            );
                            lvProduse.setAdapter(adapter);

                            Toast.makeText(
                                    MainActivity.this,
                                    "S-au incarcat " + lista.size() + " elemente!",
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            Toast.makeText(
                                    MainActivity.this,
                                    "Eroare: " + e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show();
                        }
                    });
                }
            }
        });
    }

    public static String downloadText(String urlString) throws Exception {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(5000);

        Scanner scanner = new Scanner(conn.getInputStream()).useDelimiter("\\A");
        String result = scanner.hasNext() ? scanner.next() : "";

        conn.disconnect();
        return result;
    }

    public static List<Produs> parsareJsonClasic(String jsonText) throws Exception {
        List<Produs> lista = new ArrayList<>();
        JSONArray array = new JSONArray(jsonText);

        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            String titlu = obj.getString("titlu");
            int an = obj.getInt("an");
            boolean disponibil = obj.getBoolean("disponibil");

            lista.add(new Produs(titlu, an, disponibil));
        }
        return lista;
    }
}