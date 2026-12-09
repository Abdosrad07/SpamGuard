package com.supptic.spamguard.model;

public class EtatServeur {
    private final String statut;

    public EtatServeur(String statut) {
        this.statut = statut;
    }

    public String getStatut() {
        return statut;
    }
}