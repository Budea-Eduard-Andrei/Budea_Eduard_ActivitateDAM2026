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
                BAZA + "0/05/Acp_tzero_dsc00309.jpg/330px-Acp_tzero_dsc00309.jpg",
                BAZA + "2/21/Alkali_battery_5.jpg/330px-Alkali_battery_5.jpg",
                BAZA + "e/ee/Photo-CarBattery.jpg/330px-Photo-CarBattery.jpg",
                BAZA + "4/41/20250825_203820_Samsung_battery_from_Samsung_Galaxy_Tab_2_7.0.jpg/330px-20250825_203820_Samsung_battery_from_Samsung_Galaxy_Tab_2_7.0.jpg",
                BAZA + "1/1a/Li_ion_laptop_battery.jpg/330px-Li_ion_laptop_battery.jpg"
        };
        String[] texte = {
                "Pachet de baterii",
                "Baterii Alcaline",
                "Baterie Auto",
                "Baterie Tabletă",
                "Baterie Laptop"
        };
        String[] linkuriPagini = {
                "https://en.wikipedia.org/wiki/Battery_pack",
                "https://ro.wikipedia.org/wiki/Baterie_alcalin%C4%83",
                "https://ro.wikipedia.org/wiki/Acumulator_cu_plumb",
                "https://en.wikipedia.org/wiki/Lithium_polymer_battery",
                "https://en.wikipedia.org/wiki/Lithium-ion_battery"
        };

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(() -> {
            List<ImaginiDomeniu> descarcate = new ArrayList<>();

            for (int i = 0; i < linkuriImagini.length; i++) {
                try {
                    URL url = new URL(linkuriImagini[i]);
                    HttpURLConnection con = (HttpURLConnection) url.openConnection();
                    InputStream is = con.getInputStream();
                    Bitmap imagine = BitmapFactory.decodeStream(is);
                    is.close();
                    con.disconnect();

                    if (imagine != null) {
                        descarcate.add(new ImaginiDomeniu(texte[i], imagine, linkuriPagini[i]));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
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
}