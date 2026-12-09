package com.supptic.spamguard.data;

public class Resultat<T> {
    public enum Etat { CHARGEMENT, SUCCES, ERREUR }

    public final Etat etat;
    public final T donnees;
    public final String message;
    public final long tempsReponse; // en millisecondes

    private Resultat(Etat etat, T donnees, String message, long tempsReponse) {
        this.etat = etat;
        this.donnees = donnees;
        this.message = message;
        this.tempsReponse = tempsReponse;
    }

    public static <T> Resultat<T> chargement() { return new Resultat<>(Etat.CHARGEMENT, null, null, 0); }

    public static <T> Resultat<T> succes(T donnees) { return new Resultat<>(Etat.SUCCES, donnees, null, 0); }

    public static <T> Resultat<T> erreur(String msg) { return new Resultat<>(Etat.ERREUR, null, msg, 0); }

    public static <T> Resultat<T> succes(T donnees, long tempsMs) { return new Resultat<>(Etat.SUCCES, donnees, null, tempsMs); }

    public static <T> Resultat<T> erreur(String msg, long tempsMs) { return new Resultat<>(Etat.ERREUR, null, msg, tempsMs); }

    public long getTempsReponse() { return tempsReponse; }
}
