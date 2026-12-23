/*
 * Projet : PharmaStock
 * Fichier : AjoutModifMedicamentActivity.java
 * Description : Ajout et modification d'un médicament
 * Responsable(s) :
 * - Sihame Ajrad & Oumayma faria
 */
package com.example.pharmastock;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Arrays;
import java.util.Calendar;

public class AjoutModifMedicamentActivity extends AppCompatActivity {

    private EditText etNom, etPrix, etQuantite, etSeuil, etFournisseur, etDate;
    private Spinner spCategorie;
    private CheckBox chkOrdonnance;
    private boolean modeModif;
    private Medicament existant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_modif_medicament);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        etNom = findViewById(R.id.etNom);
        etPrix = findViewById(R.id.etPrix);
        etQuantite = findViewById(R.id.etQuantite);
        etSeuil = findViewById(R.id.etSeuil);
        etFournisseur = findViewById(R.id.etFournisseur);
        etDate = findViewById(R.id.etDate);
        spCategorie = findViewById(R.id.spCategorie);
        chkOrdonnance = findViewById(R.id.chkOrdonnance);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, DataStore.CATEGORIES);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(catAdapter);

        // Mode : ajout ou modification
        modeModif = "modification".equals(getIntent().getStringExtra("mode"));
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(modeModif ? R.string.title_modif : R.string.title_ajout);
        }

        if (modeModif) {
            existant = DataStore.getById(this, getIntent().getIntExtra("id_medicament", -1));
            if (existant != null) {
                etNom.setText(existant.getNom());
                spCategorie.setSelection(Arrays.asList(DataStore.CATEGORIES).indexOf(existant.getCategorie()));
                etPrix.setText(String.valueOf(existant.getPrix()));
                etQuantite.setText(String.valueOf(existant.getQuantite()));
                etSeuil.setText(String.valueOf(existant.getSeuilAlerte()));
                etFournisseur.setText(existant.getFournisseur());
                etDate.setText(existant.getDateExpiration());
                chkOrdonnance.setChecked(existant.isOrdonnance());
            }
        }

        // DatePickerDialog
        etDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) ->
                    etDate.setText(String.format("%02d/%02d/%d", d, m + 1, y)),
                    c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSave.setOnClickListener(v -> enregistrer());

        btnCancel.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    private void enregistrer() {
        String nom = etNom.getText().toString().trim();
        String fournisseur = etFournisseur.getText().toString().trim();
        String date = etDate.getText().toString().trim();
        String categorie = (String) spCategorie.getSelectedItem();

        if (nom.isEmpty()) {
            etNom.setError(getString(R.string.err_required));
            return;
        }
        if (date.isEmpty()) {
            etDate.setError(getString(R.string.err_required));
            return;
        }

        double prix;
        int quantite, seuil;
        try {
            prix = Double.parseDouble(etPrix.getText().toString().trim());
        } catch (NumberFormatException e) {
            etPrix.setError(getString(R.string.err_number));
            return;
        }
        try {
            quantite = Integer.parseInt(etQuantite.getText().toString().trim());
        } catch (NumberFormatException e) {
            etQuantite.setError(getString(R.string.err_number));
            return;
        }
        try {
            seuil = Integer.parseInt(etSeuil.getText().toString().trim());
        } catch (NumberFormatException e) {
            etSeuil.setError(getString(R.string.err_number));
            return;
        }
        if (fournisseur.isEmpty()) fournisseur = "-";
        boolean ordonnance = chkOrdonnance.isChecked();

        if (modeModif && existant != null) {
            existant.setNom(nom);
            existant.setCategorie(categorie);
            existant.setPrix(prix);
            existant.setQuantite(quantite);
            existant.setSeuilAlerte(seuil);
            existant.setFournisseur(fournisseur);
            existant.setDateExpiration(date);
            existant.setOrdonnance(ordonnance);
            DataStore.save(this, existant);
        } else {
            DataStore.save(this, new Medicament(nom, categorie, quantite, prix,
                    seuil, date, fournisseur, ordonnance));
        }

        Intent result = new Intent();
        result.putExtra("nom_medicament", nom);
        setResult(RESULT_OK, result);
        Toast.makeText(this, nom, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        setResult(RESULT_CANCELED);
        finish();
        return true;
    }
}