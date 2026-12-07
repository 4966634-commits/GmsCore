package com.heytap.health.base.view.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hkc;
import java.util.List;

/* loaded from: classes8.dex */
public class MultiLayoutAdapter extends RecyclerView.Adapter<GeneralViewHolder> {
    public List<? extends hkc> i;
    public Context j;

    public static class GeneralViewHolder extends RecyclerView.ViewHolder {
        public GeneralViewHolder(@NonNull View view) {
            super(view);
        }
    }

    public MultiLayoutAdapter(Context context, List<? extends hkc> list) {
        this.j = context;
        this.i = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.i.get(i).a();
    }

    public List<? extends hkc> s() {
        return this.i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull GeneralViewHolder generalViewHolder, int i) {
        this.i.get(i).b(generalViewHolder, i, this.j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull GeneralViewHolder generalViewHolder, int i, @NonNull List<Object> list) {
        onBindViewHolder(generalViewHolder, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public GeneralViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new GeneralViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }

    public void w(List<? extends hkc> list) {
        this.i = list;
        notifyDataSetChanged();
    }
}
