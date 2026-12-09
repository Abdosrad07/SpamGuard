package com.supptic.spamguard.model;

public class Analyse {
    private final String texte;
    private final ReponseAnalyse reponse;
    private final long horodatage;
    private final long tempsReponse; // en millisecondes

    public Analyse(String texte, ReponseAnalyse reponse, long tempsReponse) {
        this.texte = texte;
        this.reponse = reponse;
        this.horodatage = System.currentTimeMillis();
        this.tempsReponse = tempsReponse;
    }

    public String getTexte() { return texte; }
    public ReponseAnalyse getReponse() { return reponse; }
    public long getHorodatage() { return horodatage; }
    public long getTempsReponse() { return tempsReponse; }
}
