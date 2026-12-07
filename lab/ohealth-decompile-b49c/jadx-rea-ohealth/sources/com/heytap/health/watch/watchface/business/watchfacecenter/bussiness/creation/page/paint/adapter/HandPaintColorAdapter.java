package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorInView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickThumbView;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView;
import com.oplus.aiunit.vision.bo8;
import com.oplus.aiunit.vision.u74;
import com.oplus.aiunit.vision.vn8;
import com.oplus.aiunit.vision.wn8;

/* loaded from: classes2.dex */
public class HandPaintColorAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LayoutInflater l;
    public int m;
    public final Context n;
    public int k = -1;
    public final String[] i = bo8.j().d();
    public final String[] j = bo8.j().c();

    public static class a extends RecyclerView.ViewHolder {
        public ImageView i;
        public HandPaintColorPickThumbView j;
        public RelativeLayout k;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.color_pick_out_view);
            this.j = (HandPaintColorPickThumbView) view.findViewById(R$id.aod_hand_paint_color_pick_in_view);
            this.k = (RelativeLayout) view.findViewById(R$id.layout_hand_paint_color_root);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public ImageView i;
        public HandPaintColorInView j;
        public RelativeLayout k;

        public b(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.aod_hand_paint_color_out_view);
            this.j = (HandPaintColorInView) view.findViewById(R$id.view_hand_paint_color_select);
            this.k = (RelativeLayout) view.findViewById(R$id.layout_hand_paint_color_root);
        }
    }

    public HandPaintColorAdapter(Context context) {
        this.m = 1;
        this.n = context;
        this.l = LayoutInflater.from(context);
        this.m = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(final int i, View view) {
        vn8.d().g(this.n, this.k, new HandPaintColorPickView.a() { // from class: com.oplus.aiunit.vision.rn8
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorPickView.a
            public final void a(int i2) {
                this.a.y(i, i2);
            }
        });
        notifyDataSetChanged();
    }

    public final void A(final boolean z, final String[] strArr) {
        wn8.a().notifyObserver(new wn8.a() { // from class: com.oplus.aiunit.vision.sn8
            @Override // com.oplus.aiunit.vision.wn8.a
            public final void a(xn8 xn8Var) {
                xn8Var.S1(z, strArr);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.length + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i == this.i.length ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == 0) {
            final b bVar = (b) viewHolder;
            bVar.j.b(Color.parseColor(this.i[i]), Color.parseColor(this.j[i]));
            bVar.i.setVisibility(i == this.m ? 0 : 4);
            bVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.pn8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.x(i, bVar, view);
                }
            });
        }
        if (itemViewType == 1) {
            a aVar = (a) viewHolder;
            int i2 = this.k;
            if (i2 == -1) {
                aVar.j.b();
                aVar.i.setVisibility(4);
            } else {
                aVar.j.d(i2, true);
                aVar.i.setVisibility(0);
            }
            aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qn8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.z(i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 1 ? new a(this.l.inflate(R$layout.watch_face_hand_paint_color_pick, viewGroup, false)) : new b(this.l.inflate(R$layout.watch_face_hand_paint_color_select, viewGroup, false));
    }

    public void w() {
        vn8.d().c();
    }

    public final /* synthetic */ void x(int i, b bVar, View view) {
        if (i == this.m) {
            return;
        }
        this.m = i;
        bVar.i.setVisibility(0);
        A(false, new String[]{this.i[i], this.j[i]});
        this.k = -1;
        notifyDataSetChanged();
    }

    public final /* synthetic */ void y(int i, int i2) {
        this.m = i;
        this.k = i2;
        A(true, new String[]{u74.a(i2, true), u74.a(this.k, true)});
        notifyDataSetChanged();
    }
}
