package com.supptic.spamguard.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.snackbar.Snackbar;
import com.supptic.spamguard.R;
import com.supptic.spamguard.model.InfosModele;
import com.supptic.spamguard.viewmodel.AnalyseViewModel;

import java.util.Locale;

public class ModeleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modele);

        MaterialToolbar toolbar = findViewById(R.id.toolbarModele);
        toolbar.setNavigationOnClickListener(v -> finish());

        AnalyseViewModel viewModel = new ViewModelProvider(this).get(AnalyseViewModel.class);
        viewModel.getInfos().observe(this, resultat -> {
            switch (resultat.etat) {
                case SUCCES:
                    afficherInfos(resultat.donnees);
                    break;
                case ERREUR:
                    Snackbar.make(findViewById(android.R.id.content), resultat.message,
                            Snackbar.LENGTH_LONG).show();
                    break;
                default:
                    break;
            }
        });
        viewModel.chargerInfos();
    }

    private void afficherInfos(InfosModele infos) {
        if (infos == null) return;
        ((TextView) findViewById(R.id.tvAlgorithme)).setText(infos.getAlgorithme());
        ((TextView) findViewById(R.id.tvExactitude)).setText(pourcentage(infos.getExactitude()));
        ((TextView) findViewById(R.id.tvPrecision)).setText(pourcentage(infos.getPrecisionSpam()));
        ((TextView) findViewById(R.id.tvRappel)).setText(pourcentage(infos.getRappelSpam()));
        ((TextView) findViewById(R.id.tvF1)).setText(pourcentage(infos.getF1Spam()));
        ((TextView) findViewById(R.id.tvNbEntrainement)).setText(getString(
                R.string.nb_entrainement_format, infos.getNbEntrainement()));
        ((TextView) findViewById(R.id.tvNbTest)).setText(getString(
                R.string.nb_test_format, infos.getNbTest()));
        ((TextView) findViewById(R.id.tvDate)).setText(getString(
                R.string.date_format, infos.getDateEntrainement()));
    }

    private String pourcentage(double valeur) {
        return String.format(Locale.FRANCE, "%.2f %%", valeur * 100);
    }
}
