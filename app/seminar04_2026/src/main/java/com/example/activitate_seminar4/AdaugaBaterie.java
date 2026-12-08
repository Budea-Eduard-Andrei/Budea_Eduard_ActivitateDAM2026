package com.example.activitate_seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdaugaBaterie extends AppCompatActivity {

    private Baterie bateriePrimita = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_baterie);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etMarca = findViewById(R.id.nume_ET);
        Switch switchFastCharge = findViewById(R.id.nume_SW);
        Spinner spinnerCapacitate = findViewById(R.id.spinnerCapacitate);
        Button btnSalveaza = findViewById(R.id.btnSalveazaDate);

        BaterieDao dao = BazaDeDate.getInstance(this).baterieDao();

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("obiect_baterie")) {
            bateriePrimita = intent.getParcelableExtra("obiect_baterie");

            if (bateriePrimita != null) {
                etMarca.setText(bateriePrimita.getMarca());
                switchFastCharge.setChecked(bateriePrimita.isEsteReincarcabila());

                String capacitateCurenta = String.valueOf(bateriePrimita.getCapacitate());
                for (int i = 0; i < spinnerCapacitate.getCount(); i++) {
                    if (spinnerCapacitate.getItemAtPosition(i).toString().equals(capacitateCurenta)) {
                        spinnerCapacitate.setSelection(i);
                        break;
                    }
                }
            }
        }

        btnSalveaza.setOnClickListener(v -> {
            String marca = etMarca.getText().toString();
            boolean areFastCharge = switchFastCharge.isChecked();
            int capacitate = Integer.parseInt(spinnerCapacitate.getSelectedItem().toString());

            Baterie baterieNoua = new Baterie(marca, capacitate, areFastCharge);

            if (bateriePrimita != null) {
                baterieNoua.setId(bateriePrimita.getId());
                dao.update(baterieNoua);
            } else {
                long idGenerat = dao.insert(baterieNoua);
                baterieNoua.setId((int) idGenerat);
            }

            Intent intentReturn = new Intent();
            intentReturn.putExtra("obiect_baterie", baterieNoua);
            setResult(RESULT_OK, intentReturn);
            finish();
        });
    }
}