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
import java.util.List;

public class MouvementStockActivity extends AppCompatActivity {

    private Spinner spMedicament;
    private RadioGroup rgType;
    private EditText etQuantite, etDate, etHeure;
    private List<Medicament> medicaments;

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

        // Spinner des médicaments (lus depuis la base)
        medicaments = DataStore.getAll(this);
        ArrayList<String> noms = new ArrayList<>();
        for (Medicament m : medicaments) noms.add(m.getNom());
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, noms);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spMedicament.setAdapter(adapter);

        // Présélection du médicament reçu (par son identifiant)
        int idRecu = getIntent().getIntExtra("id_medicament", -1);
        for (int i = 0; i < medicaments.size(); i++) {
            if (medicaments.get(i).getId() == idRecu) {
                spMedicament.setSelection(i);
                break;
            }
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
        int index = spMedicament.getSelectedItemPosition();
        if (index < 0 || index >= medicaments.size()) return;
        Medicament m = medicaments.get(index);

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
        final String date = etDate.getText().toString().trim();
        final String heure = etHeure.getText().toString().trim();
        if (date.isEmpty()) {
            etDate.setError(getString(R.string.err_required));
            return;
        }
        if (heure.isEmpty()) {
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
                    DataStore.save(this, m);

                    // Historique : date, heure, type et quantité sont enregistrés
                    DataStore.enregistrerMouvement(this, new MouvementStock(
                            m.getId(),
                            entree ? MouvementStock.ENTREE : MouvementStock.SORTIE,
                            qte, date, heure));

                    setResult(RESULT_OK);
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
