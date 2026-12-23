/*
 * Projet : PharmaStock
 * Fichier : Utilisateur.java
 * Description : Entité Room représentant un compte pharmacien (table "utilisateur")
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Entity(tableName = "utilisateur", indices = {@Index(value = "login", unique = true)})
public class Utilisateur {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String login;

    /** Mot de passe haché en SHA-256 (jamais stocké en clair). */
    private String motDePasse;

    public Utilisateur() { }

    @Ignore
    public Utilisateur(String login, String motDePasseHache) {
        this.login = login;
        this.motDePasse = motDePasseHache;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    /** Retourne le hachage SHA-256 hexadécimal d'un texte. */
    public static String hash(String texte) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] octets = md.digest(texte.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : octets) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
