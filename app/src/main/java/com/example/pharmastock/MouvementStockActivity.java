/*
 * Projet : PharmaStock
 * Fichier : MouvementStockActivity.java
 * Description : Enregistrement des entrées et sorties de stock
 * Responsable(s) :
 * -Fetouaki younes & Reffouch aamer
 */
package com.example.pharmastock;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.Calendar;

public class MouvementStockActivity extends AppCompatActivity {

    private Spinner spMedicament;
    private RadioGroup rgType;
    private EditText etQuantite, etDate, etHeure;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mouvement_stock);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        spMedicament = findViewById(R.id.spMedicament);
        rgType = findViewById(R.id.rgType);
        etQuantite = findViewById(R.id.etQuantite);
        etDate = findViewById(R.id.etDate);
        etHeure = findViewById(R.id.etHeure);
        Button btnValider = findViewById(R.id.btnValider);

        // Spinner des médicaments
        ArrayList<String> noms = new ArrayList<>();
        for (Medicament m : DataStore.medicaments) noms.add(m.getNom());
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, noms);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMedicament.setAdapter(adapter);

        // Présélection du médicament reçu en extra
        String nomRecu = getIntent().getStringExtra("nom_medicament");
        if (nomRecu != null && noms.contains(nomRecu)) {
            spMedicament.setSelection(noms.indexOf(nomRecu));
        }

        // DatePickerDialog
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    etDate.setText(String.format("%02d/%02d/%d", d, m + 1, y)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        // TimePickerDialog
        etHeure.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new TimePickerDialog(this, (view, h, min) ->
                    etHeure.setText(String.format("%02d:%02d", h, min)),
                    c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });

        btnValider.setOnClickListener(v -> valider());
    }

    private void valider() {
        Medicament m = DataStore.getByNom((String) spMedicament.getSelectedItem());
        if (m == null) return;

        int saisie;
        try {
            saisie = Integer.parseInt(etQuantite.getText().toString().trim());
        } catch (NumberFormatException e) {
            saisie = 0;
        }
        final int qte = saisie;
        final boolean entree = rgType.getCheckedRadioButtonId() == R.id.rbEntree;

        if (qte <= 0) {
            etQuantite.setError(getString(R.string.err_qty));
            return;
        }
        if (!entree && qte > m.getQuantite()) {
            etQuantite.setError(getString(R.string.err_stock));
            Toast.makeText(this, R.string.err_stock, Toast.LENGTH_SHORT).show();
            return;
        }
        if (etDate.getText().toString().trim().isEmpty()) {
            etDate.setError(getString(R.string.err_required));
            return;
        }
        if (etHeure.getText().toString().trim().isEmpty()) {
            etHeure.setError(getString(R.string.err_required));
            return;
        }

        String type = getString(entree ? R.string.type_entree : R.string.type_sortie);

        new AlertDialog.Builder(this)
                .setTitle(R.string.mvt_confirm_title)
                .setMessage(getString(R.string.mvt_confirm_msg, type, qte, m.getNom()))
                .setPositiveButton(R.string.yes, (d, w) -> {
                    int nouvelle = entree ? m.getQuantite() + qte : m.getQuantite() - qte;
                    m.setQuantite(nouvelle);

                    Intent result = new Intent();
                    result.putExtra("quantite", nouvelle);
                    setResult(RESULT_OK, result);
                    finish();
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}