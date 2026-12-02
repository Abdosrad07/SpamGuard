package com.supptic.spamguard.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.supptic.spamguard.R;
import com.supptic.spamguard.model.Analyse;

import java.util.ArrayList;
import java.util.List;

public class AnalyseAdapter extends RecyclerView.Adapter<AnalyseAdapter.ViewHolder> {
    private final List<Analyse> analyses = new ArrayList<>();

    public void submitList(List<Analyse> nouvellesAnalyses) {
        analyses.clear();
        if (nouvellesAnalyses != null) analyses.addAll(nouvellesAnalyses);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_analyse, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Analyse analyse = analyses.get(position);
        boolean spam = analyse.getReponse().isSpam();
        holder.tvTexte.setText(analyse.getTexte());
        holder.tvVerdict.setText(spam ? R.string.verdict_spam : R.string.verdict_fiable);
        holder.tvVerdict.setTextColor(ContextCompat.getColor(holder.itemView.getContext(),
                spam ? R.color.danger : R.color.safe));
        holder.tvConfiance.setText(holder.itemView.getContext().getString(
                R.string.pourcentage_format, analyse.getReponse().getConfiance()));
    }

    @Override
    public int getItemCount() { return analyses.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvTexte;
        final TextView tvVerdict;
        final TextView tvConfiance;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTexte = itemView.findViewById(R.id.tvTexte);
            tvVerdict = itemView.findViewById(R.id.tvVerdict);
            tvConfiance = itemView.findViewById(R.id.tvConfiance);
        }
    }
}
