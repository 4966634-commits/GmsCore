package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class ed2 extends RecyclerView.Adapter<a> {
    public final List<fd2> i;
    public final Context j;
    public int k = 0;
    public int l = 0;
    public int m = 0;
    public int n = 16;
    public int o = 328;

    public static class a extends RecyclerView.ViewHolder {
        public final ImageView i;
        public final TextView j;
        public final TextView k;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(com.support.dialog.R$id.pager_item_im);
            this.j = (TextView) view.findViewById(com.support.dialog.R$id.guide_tips_title);
            this.k = (TextView) view.findViewById(com.support.dialog.R$id.guide_tips_description);
        }
    }

    public ed2(@NonNull Context context, @NonNull List<fd2> list) {
        this.j = context;
        this.i = new ArrayList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public final int s(int i) {
        return Math.round(this.j.getResources().getDisplayMetrics().density * i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        fd2 fd2Var = this.i.get(i);
        if (fd2Var.b() != 0) {
            aVar.i.setImageResource(fd2Var.b());
            aVar.i.setVisibility(0);
        } else {
            aVar.i.setVisibility(8);
        }
        aVar.j.setText(fd2Var.c());
        aVar.k.setText(fd2Var.a());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar.i.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(this.k, this.l, this.m, this.n);
            marginLayoutParams.height = s(this.o);
            aVar.i.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(com.support.dialog.R$layout.coui_guide_page_item, viewGroup, false));
    }

    public void v(int i) {
        this.o = i;
        notifyDataSetChanged();
    }

    public void w(int i, int i2, int i3, int i4) {
        this.k = i;
        this.l = i2;
        this.m = i3;
        this.n = i4;
        notifyDataSetChanged();
    }
}
