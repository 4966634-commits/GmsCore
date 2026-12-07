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
import com.oplus.aiunit.vision.bo8;
import com.oplus.aiunit.vision.do8;
import com.oplus.aiunit.vision.wn8;
import com.oplus.aiunit.vision.xn8;

/* loaded from: classes2.dex */
public class HandPaintShapeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final LayoutInflater m;
    public final Context o;
    public int n = 0;
    public final do8 p = new do8();
    public final int[] j = bo8.j().e();
    public final int[] l = bo8.j().f();
    public final int[] i = bo8.j().h();
    public final int[] k = bo8.j().g();

    public static class a extends RecyclerView.ViewHolder {
        public ImageView i;
        public ImageView j;
        public RelativeLayout k;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.hand_shape_out_view);
            this.j = (ImageView) view.findViewById(R$id.hand_shape_in_view);
            this.k = (RelativeLayout) view.findViewById(R$id.layout_hand_paint_shape_root);
        }
    }

    public HandPaintShapeAdapter(Context context) {
        this.o = context;
        this.m = LayoutInflater.from(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(int i, View view) {
        if (i == this.n) {
            return;
        }
        this.n = i;
        w();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        a aVar = (a) viewHolder;
        if (i == this.n) {
            aVar.i.setBackground(this.o.getDrawable(R$drawable.watch_face_handpaint_shape_select));
        } else {
            aVar.i.setBackground(this.o.getDrawable(R$drawable.watch_face_handpaint_shape_no_select));
        }
        aVar.j.setImageResource(this.i[i]);
        aVar.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eo8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(this.m.inflate(R$layout.watch_face_hand_paint_shape_select, viewGroup, false));
    }

    public final /* synthetic */ void u(xn8 xn8Var) {
        do8 do8Var = this.p;
        int[] iArr = this.i;
        int i = this.n;
        xn8Var.G0(do8Var, iArr[i], i);
    }

    public final void w() {
        this.p.d(this.j[this.n] == 1);
        this.p.e(this.l[this.n]);
        this.p.f(this.k[this.n]);
        wn8.a().notifyObserver(new wn8.a() { // from class: com.oplus.aiunit.vision.fo8
            @Override // com.oplus.aiunit.vision.wn8.a
            public final void a(xn8 xn8Var) {
                this.a.u(xn8Var);
            }
        });
    }
}
