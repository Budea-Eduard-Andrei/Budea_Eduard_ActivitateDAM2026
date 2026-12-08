package com.example.activitate_seminar4;

import java.util.List;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListaBaterii extends AppCompatActivity {

    private final ArrayList<Baterie> listaBaterii = new ArrayList<>();
    private BaterieAdapter adapter;
    private BaterieDao dao;
    private TextView tvNumar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_baterii);

        ListView listView = findViewById(R.id.listViewBaterii);
        Button btnInapoi = findViewById(R.id.btnInapoi);
        Button btnCauta = findViewById(R.id.btnCauta);
        EditText etCautaMarca = findViewById(R.id.etCautaMarca);
        tvNumar = findViewById(R.id.tvNumar);

        dao = BazaDeDate.getInstance(this).baterieDao();

        adapter = new BaterieAdapter(this, R.layout.layoutlistview, listaBaterii);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intentModifica = new Intent(ListaBaterii.this, AdaugaBaterie.class);
            intentModifica.putExtra("obiect_baterie", listaBaterii.get(position));
            startActivity(intentModifica);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            dao.delete(listaBaterii.get(position));
            incarcaLista();
            Toast.makeText(this, "Baterie ștearsă!", Toast.LENGTH_SHORT).show();
            return true;
        });

        btnCauta.setOnClickListener(v -> {
            String marca = etCautaMarca.getText().toString().trim();
            Baterie gasita = dao.getDupaMarca(marca);
            if (gasita != null) {
                Toast.makeText(this, gasita.toString(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Nu există nicio baterie cu marca " + marca, Toast.LENGTH_SHORT).show();
            }
        });

        Button btnCapacitate = findViewById(R.id.btnCapacitate);
        Button btnFastCharge = findViewById(R.id.btnFastCharge);
        Button btnSorteaza = findViewById(R.id.btnSorteaza);
        Button btnToate = findViewById(R.id.btnToate);

        btnCapacitate.setOnClickListener(v -> afiseaza(dao.getCuCapacitateMinima(10000)));
        btnFastCharge.setOnClickListener(v -> afiseaza(dao.getDupaFastCharge(true)));
        btnSorteaza.setOnClickListener(v -> afiseaza(dao.getOrdonateDupaCapacitate()));
        btnToate.setOnClickListener(v -> incarcaLista());

        btnInapoi.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        incarcaLista();
    }

    private void incarcaLista() {
        listaBaterii.clear();
        listaBaterii.addAll(dao.getAll());
        adapter.notifyDataSetChanged();
        tvNumar.setText("Baterii în baza de date: " + dao.getNumarBaterii());
    }

    private void afiseaza(List<Baterie> rezultat) {
        listaBaterii.clear();
        listaBaterii.addAll(rezultat);
        adapter.notifyDataSetChanged();
        tvNumar.setText("Rezultate: " + rezultat.size());
    }

}