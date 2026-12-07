package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.oplus.aiunit.vision.wn8;
import com.oplus.aiunit.vision.xn8;

/* loaded from: classes2.dex */
public class HandPaintLineAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public LayoutInflater i;
    public int j = 0;

    public static class a extends RecyclerView.ViewHolder {
        public ImageView i;
        public ImageView j;
        public RelativeLayout k;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.hand_select_out_view);
            this.j = (ImageView) view.findViewById(R$id.hand_select_in_view);
            this.k = (RelativeLayout) view.findViewById(R$id.layout_hand_paint_line_root);
        }
    }

    public HandPaintLineAdapter(Context context) {
        this.i = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        final a aVar = (a) viewHolder;
        aVar.i.setVisibility(i == this.j ? 0 : 8);
        if (i == 0) {
            aVar.j.setImageResource(R$drawable.watch_face_hand_paint_line_silk);
        } else if (i == 1) {
            aVar.j.setImageResource(R$drawable.watch_face_hand_paint_line_texture);
        }
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zn8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(i, aVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(this.i.inflate(R$layout.watch_face_hand_paint_line_item, viewGroup, false));
    }

    public final /* synthetic */ void u(xn8 xn8Var) {
        xn8Var.W0(this.j);
    }

    public final /* synthetic */ void v(int i, a aVar, View view) {
        if (i == this.j) {
            return;
        }
        this.j = i;
        aVar.i.setVisibility(0);
        w();
        notifyDataSetChanged();
    }

    public final void w() {
        wn8.a().notifyObserver(new wn8.a() { // from class: com.oplus.aiunit.vision.ao8
            @Override // com.oplus.aiunit.vision.wn8.a
            public final void a(xn8 xn8Var) {
                this.a.u(xn8Var);
            }
        });
    }
}
