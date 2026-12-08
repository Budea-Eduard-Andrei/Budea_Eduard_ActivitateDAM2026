package com.example.activitate_seminar4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ListaImagini extends AppCompatActivity {

    private static final String BAZA = "https://upload.wikimedia.org/wikipedia/commons/thumb/";

    private final List<ImaginiDomeniu> listaObiecte = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_imagini);

        ListView lv = findViewById(R.id.imagini);
        Toast.makeText(this, "Se descarcă imaginile...", Toast.LENGTH_SHORT).show();

        String[] linkuriImagini = {
                BAZA + "d/d8/17-11-13-Powerbank-Anker_RR79816.jpg/330px-17-11-13-Powerbank-Anker_RR79816.jpg",
                BAZA + "9/97/Powerbank_Xiaomi%2C_1.jpg/330px-Powerbank_Xiaomi%2C_1.jpg",
                BAZA + "e/ef/SAMSUNG_BATTERY_PACK_%28POWER_BANK%29_EB-PG850.jpg/330px-SAMSUNG_BATTERY_PACK_%28POWER_BANK%29_EB-PG850.jpg",
                BAZA + "a/a0/Powerbank_Trust_24677-02.jpg/330px-Powerbank_Trust_24677-02.jpg",
                BAZA + "6/6f/2023_Powerbank_Green_Cell_PowerPlay_20_%281%29.jpg/330px-2023_Powerbank_Green_Cell_PowerPlay_20_%281%29.jpg"
        };
        String[] texte = {
                "Baterie externă Anker",
                "Baterie externă Xiaomi",
                "Baterie externă Samsung",
                "Baterie externă Trust",
                "Baterie externă Green Cell"
        };
        String[] linkuriPagini = {
                "https://en.wikipedia.org/wiki/Anker_Innovations",
                "https://en.wikipedia.org/wiki/Xiaomi",
                "https://en.wikipedia.org/wiki/Samsung_Electronics",
                "https://en.wikipedia.org/wiki/Power_bank",
                "https://en.wikipedia.org/wiki/Lithium-ion_battery"
        };

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            List<ImaginiDomeniu> descarcate = new ArrayList<>();

            for (int i = 0; i < linkuriImagini.length; i++) {
                Bitmap imagine = descarcaImagine(linkuriImagini[i]);
                if (imagine != null) {
                    descarcate.add(new ImaginiDomeniu(texte[i], imagine, linkuriPagini[i]));
                }
            }

            handler.post(() -> {
                listaObiecte.clear();
                listaObiecte.addAll(descarcate);

                ImagineAdapter adapter = new ImagineAdapter(ListaImagini.this, R.layout.item_imagine, listaObiecte);
                lv.setAdapter(adapter);

                if (descarcate.size() < linkuriImagini.length) {
                    Toast.makeText(ListaImagini.this,
                            "S-au descărcat " + descarcate.size() + " imagini din " + linkuriImagini.length,
                            Toast.LENGTH_LONG).show();
                }
            });
        });

        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(ListaImagini.this, WebViewActivity.class);
            it.putExtra("link", listaObiecte.get(position).getLink());
            startActivity(it);
        });
    }

    private Bitmap descarcaImagine(String link) {
        for (int incercare = 1; incercare <= 3; incercare++) {
            try {
                URL url = new URL(link);
                HttpURLConnection con = (HttpURLConnection) url.openConnection();
                con.setRequestProperty("User-Agent", "ActivitateSeminar4/1.0 (Android; proiect studentesc)");
                con.setConnectTimeout(10000);
                con.setReadTimeout(10000);

                InputStream is = con.getInputStream();
                Bitmap imagine = BitmapFactory.decodeStream(is);
                is.close();
                con.disconnect();

                if (imagine != null) {
                    return imagine;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                return null;
            }
        }
        return null;
    }
}