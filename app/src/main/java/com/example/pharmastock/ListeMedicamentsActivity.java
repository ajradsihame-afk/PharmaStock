/*
 * Projet : PharmaStock
 * Fichier : ListeMedicamentsActivity.java
 * Description : Liste, recherche et filtre des médicaments
 * Responsable(s) :
 * - Sihame Ajrad & Oumayma faria
 */
package com.example.pharmastock;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.Arrays;

public class ListeMedicamentsActivity extends AppCompatActivity {

    private EditText etSearch;
    private Spinner spCategorie;
    private ListView listView;

    private final ArrayList<Medicament> affiches = new ArrayList<>();
    private final ArrayList<String> libelles = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> filtrer());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_medicaments);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            String username = getIntent().getStringExtra("username");
            if (username != null) getSupportActionBar().setSubtitle(username);
        }

        etSearch = findViewById(R.id.etSearch);
        spCategorie = findViewById(R.id.spCategorie);
        listView = findViewById(R.id.listMedicaments);
        Button btnAjouter = findViewById(R.id.btnAjouter);

        // Adapter de la liste
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, libelles);
        listView.setAdapter(adapter);

        // Adapter du Spinner (catégories)
        ArrayList<String> cats = new ArrayList<>();
        cats.add(getString(R.string.all_categories));
        cats.addAll(Arrays.asList(DataStore.CATEGORIES));
        ArrayAdapter<String> catAdapter =
                new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, cats);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategorie.setAdapter(catAdapter);

        spCategorie.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filtrer();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrer();
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        listView.setOnItemClickListener((parent, view, pos, id) -> {
            Medicament m = affiches.get(pos);
            Intent intent = new Intent(this, DetailMedicamentActivity.class);
            intent.putExtra("nom_medicament", m.getNom());
            intent.putExtra("position", DataStore.medicaments.indexOf(m));
            launcher.launch(intent);
        });

        btnAjouter.setOnClickListener(v -> {
            Intent intent = new Intent(this, AjoutModifMedicamentActivity.class);
            intent.putExtra("mode", "ajout");
            launcher.launch(intent);
        });

        filtrer();
    }

    /** Reconstruit la liste affichée selon le texte recherché et la catégorie. */
    private void filtrer() {
        String q = etSearch.getText().toString().trim().toLowerCase();
        String cat = (String) spCategorie.getSelectedItem();
        boolean toutes = cat == null || cat.equals(getString(R.string.all_categories));

        affiches.clear();
        libelles.clear();
        for (Medicament m : DataStore.medicaments) {
            boolean okNom = m.getNom().toLowerCase().contains(q);
            boolean okCat = toutes || m.getCategorie().equals(cat);
            if (okNom && okCat) {
                affiches.add(m);
                libelles.add(m.getNom() + "   •   " + getString(R.string.qty_label, m.getQuantite()));
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        filtrer();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}