package com.supptic.spamguard.data;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import android.util.Log;

import com.google.gson.JsonParser;
import com.supptic.spamguard.model.Analyse;
import com.supptic.spamguard.model.EtatServeur;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.model.ReponseAnalyse;
import com.supptic.spamguard.model.RequeteAnalyse;
import com.supptic.spamguard.network.ApiService;
import com.supptic.spamguard.network.RetrofitClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AnalyseRepository {
    private static AnalyseRepository instance;
    private final ApiService api = RetrofitClient.getApi();
    private final MutableLiveData<List<Analyse>> historique = new MutableLiveData<>(new ArrayList<>());

    public static synchronized AnalyseRepository getInstance() {
        if (instance == null) instance = new AnalyseRepository();
        return instance;
    }

    public LiveData<List<Analyse>> getHistorique() { return historique; }

    public void analyser(String texte, Rappel<ReponseAnalyse> rappel) {
        long debut = System.currentTimeMillis();
        executer(RetrofitClient.getApi().analyser(new RequeteAnalyse(texte)), resultat -> {
            if (resultat.etat == Resultat.Etat.SUCCES) {
                List<Analyse> liste = new ArrayList<>(historique.getValue());
                liste.add(0, new Analyse(texte, resultat.donnees, resultat.tempsReponse));
                historique.setValue(liste);
            }
            rappel.surResultat(resultat);
        }, debut);
    }

    public void infosModele(Rappel<InfosModele> rappel) {
        executer(RetrofitClient.getApi().infosModele(), rappel, 0L);
    }

    public void verifierServeur(Rappel<EtatServeur> rappel) {
        executer(RetrofitClient.getApi().sante(), rappel, 0L);
    }

    public void viderHistorique() {
        historique.setValue(new ArrayList<>());
    }

    private <T> void executer(Call<T> appel, Rappel<T> rappel, long debut) {
        appel.enqueue(new Callback<T>() {
            @Override
            public void onResponse(@NonNull Call<T> call, @NonNull Response<T> response) {
                long duree = debut == 0 ? 0 : System.currentTimeMillis() - debut;
                if (response.isSuccessful()) {
                    rappel.surResultat(Resultat.succes(response.body(), duree));
                } else {
                    rappel.surResultat(Resultat.erreur(messageErreur(response), duree));
                }
            }

            @Override
            public void onFailure(@NonNull Call<T> call, @NonNull Throwable t) {
                long duree = debut == 0 ? 0 : System.currentTimeMillis() - debut;
                String message = t.getClass().getSimpleName() + ": " + t.getMessage();
                Log.e("AnalyseRepository", message, t);
                rappel.surResultat(Resultat.erreur(message, duree));
            }
        });
    }

    private String messageErreur(Response<?> response) {
        try {
            String corps = response.errorBody() != null ? response.errorBody().string() : "";
            return JsonParser.parseString(corps).getAsJsonObject().get("message").getAsString();
        } catch (Exception e) {
            return "Erreur " + response.code();
        }
    }
}
