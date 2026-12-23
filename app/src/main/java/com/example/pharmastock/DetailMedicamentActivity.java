/*
 * Projet : PharmaStock
 * Fichier : DetailMedicamentActivity.java
 * Description : Fiche détaillée d'un médicament (modifier / supprimer)
 * Responsable(s) :
 * -Sihame Ajrad & Oumayma faria
 */
package com.example.pharmastock;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class DetailMedicamentActivity extends AppCompatActivity {

    private TextView tvNom, tvCategorie, tvQuantite, tvPrix, tvSeuil,
            tvExpiration, tvFournisseur, tvOrdonnance;
    private int idMedicament;
    private Medicament med;

    // Retour de la modification ou du mouvement de stock
    private final ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            setResult(RESULT_OK);
                        }
                        afficher();
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_medicament);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvNom = findViewById(R.id.tvNom);
        tvCategorie = findViewById(R.id.tvCategorie);
        tvQuantite = findViewById(R.id.tvQuantite);
        tvPrix = findViewById(R.id.tvPrix);
        tvSeuil = findViewById(R.id.tvSeuil);
        tvExpiration = findViewById(R.id.tvExpiration);
        tvFournisseur = findViewById(R.id.tvFournisseur);
        tvOrdonnance = findViewById(R.id.tvOrdonnance);
        Button btnMouvement = findViewById(R.id.btnMouvement);
        Button btnOptions = findViewById(R.id.btnOptions);

        idMedicament = getIntent().getIntExtra("id_medicament", -1);

        btnMouvement.setOnClickListener(v -> {
            Intent intent = new Intent(this, MouvementStockActivity.class);
            intent.putExtra("id_medicament", idMedicament);
            launcher.launch(intent);
        });

        // PopupMenu : Modifier / Supprimer
        btnOptions.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v);
            popup.getMenuInflater().inflate(R.menu.menu_popup_detail, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.popup_modifier) {
                    Intent intent = new Intent(this, AjoutModifMedicamentActivity.class);
                    intent.putExtra("mode", "modification");
                    intent.putExtra("id_medicament", idMedicament);
                    launcher.launch(intent);
                    return true;
                } else if (item.getItemId() == R.id.popup_supprimer) {
                    confirmerSuppression();
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    private void afficher() {
        med = DataStore.getById(this, idMedicament);
        if (med == null) {
            finish();
            return;
        }
        tvNom.setText(med.getNom());
        tvCategorie.setText(med.getCategorie());
        tvQuantite.setText(String.valueOf(med.getQuantite()));
        tvPrix.setText(String.format("%.2f", med.getPrix()));
        tvSeuil.setText(String.valueOf(med.getSeuilAlerte()));
        tvExpiration.setText(med.getDateExpiration());
        tvFournisseur.setText(med.getFournisseur());
        tvOrdonnance.setText(med.isOrdonnance() ? getString(R.string.yes) : getString(R.string.no));
    }

    private void confirmerSuppression() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_title)
                .setMessage(getString(R.string.delete_msg, med.getNom()))
                .setPositiveButton(R.string.yes, (d, w) -> {
                    DataStore.delete(this, med);
                    setResult(RESULT_OK);
                    finish();
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        afficher(); // la quantité a pu changer
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}