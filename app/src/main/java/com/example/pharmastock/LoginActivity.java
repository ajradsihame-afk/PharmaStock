/*
 * Projet : PharmaStock
 * Fichier : LoginActivity.java
 * Description : Interface d'authentification du pharmacien
 * Responsable(s) :
 * -Fetouaki younes & Reffouch aamer
 */
package com.example.pharmastock;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, R.string.err_empty, Toast.LENGTH_SHORT).show();
                return;
            }

            Utilisateur u = AppDatabase.get(this).utilisateurDao().findByLogin(user);
            if (u != null && u.getMotDePasse().equals(Utilisateur.hash(pass))) {
                Intent intent = new Intent(this, AccueilActivity.class);
                intent.putExtra("username", user);
                startActivity(intent);
                finish();
            } else {
                etPassword.setError(getString(R.string.err_login));
                Toast.makeText(this, R.string.err_login, Toast.LENGTH_SHORT).show();
            }
        });
    }
}