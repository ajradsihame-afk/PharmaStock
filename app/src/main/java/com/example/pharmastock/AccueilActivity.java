/*
 * Projet : PharmaStock
 * Fichier : AccueilActivity.java
 * Description : Tableau de bord, indicateurs et accès aux modules
 * Responsable(s) :
 * - Fetouaki younes & Reffouch aamer
 */
package com.example.pharmastock;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AccueilActivity extends AppCompatActivity {

    private static final String TAG = "CYCLE";

    private TextView tvBienvenue, tvTotal, tvLow, tvExpiring;
    private String username;

    private final ActivityResultLauncher<Intent> mouvementLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> majIndicateurs());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);
        Log.d(TAG, "AccueilActivity : onCreate");

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        tvBienvenue = findViewById(R.id.tvBienvenue);
        tvTotal = findViewById(R.id.tvTotal);
        tvLow = findViewById(R.id.tvLow);
        tvExpiring = findViewById(R.id.tvExpiring);
        Button btnMedicaments = findViewById(R.id.btnMedicaments);
        Button btnMouvements = findViewById(R.id.btnMouvements);

        username = getIntent().getStringExtra("username");
        if (username == null) username = "admin";
        tvBienvenue.setText(getString(R.string.welcome, username));

        btnMedicaments.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListeMedicamentsActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        btnMouvements.setOnClickListener(v ->
                mouvementLauncher.launch(new Intent(this, MouvementStockActivity.class)));
    }

    private void majIndicateurs() {
        java.util.List<Medicament> tous = DataStore.getAll(this);
        int total = tous.size();
        int faible = 0;
        int peremption = 0;
        for (Medicament m : tous) {
            if (m.isStockFaible()) faible++;
            if (m.isProcheExpiration()) peremption++;
        }
        tvTotal.setText(String.valueOf(total));
        tvLow.setText(String.valueOf(faible));
        tvExpiring.setText(String.valueOf(peremption));
    }

    // ----- Options Menu -----
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_accueil, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_deconnexion) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.logout_title)
                    .setMessage(R.string.logout_msg)
                    .setPositiveButton(R.string.yes, (d, w) -> {
                        Intent intent = new Intent(this, LoginActivity.class);
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton(R.string.no, null)
                    .show();
            return true;
        } else if (id == R.id.action_apropos) {
            new AlertDialog.Builder(this)
                    .setTitle(R.string.menu_apropos)
                    .setMessage(R.string.about_msg)
                    .setPositiveButton(R.string.ok, null)
                    .show();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ----- Cycle de vie -----
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "AccueilActivity : onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "AccueilActivity : onResume");
        majIndicateurs(); // actualisation au retour des autres écrans
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "AccueilActivity : onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "AccueilActivity : onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "AccueilActivity : onDestroy");
    }
}