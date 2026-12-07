package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.paint.widget.HandPaintColorInView;
import com.oplus.aiunit.vision.bo8;
import com.oplus.aiunit.vision.do8;
import com.oplus.aiunit.vision.wn8;
import com.oplus.aiunit.vision.xn8;

/* loaded from: classes2.dex */
public class HandPaintTabAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements xn8 {
    public final LayoutInflater i;
    public a j;
    public int k;
    public String[] l;
    public int m;

    public interface a {
        void r9(int i);
    }

    public static class b extends RecyclerView.ViewHolder {
        public ImageView i;
        public ImageView j;
        public HandPaintColorInView k;
        public TextView l;
        public View m;

        public b(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_hand_paint_tab_selected_bg);
            this.j = (ImageView) view.findViewById(R$id.iv_hand_paint_tab_select);
            this.k = (HandPaintColorInView) view.findViewById(R$id.view_hand_paint_color_select);
            this.m = view.findViewById(R$id.layout_hand_paint_tab_root);
            TextView textView = (TextView) view.findViewById(R$id.tv_title);
            this.l = textView;
            textView.setSelected(true);
        }
    }

    public HandPaintTabAdapter(Context context, int i) {
        this.l = null;
        this.m = 0;
        this.i = LayoutInflater.from(context);
        this.k = i;
        this.m = bo8.j().h()[0];
        this.l = bo8.j().a();
        wn8.a().b(this);
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void G0(do8 do8Var, int i, int i2) {
        this.m = i;
        notifyDataSetChanged();
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void S1(boolean z, String[] strArr) {
        this.l = strArr;
        notifyDataSetChanged();
    }

    @Override // com.oplus.aiunit.vision.xn8
    public void W0(int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        final b bVar = (b) viewHolder;
        bVar.i.setVisibility(i == this.k ? 0 : 8);
        if (i == 0) {
            bVar.j.setImageResource(0);
            String[] strArr = this.l;
            if (strArr == null || strArr.length <= 1) {
                bVar.k.setVisibility(8);
            } else {
                bVar.k.b(Color.parseColor(strArr[0]), Color.parseColor(this.l[1]));
                bVar.k.setVisibility(0);
            }
            bVar.l.setText(R$string.watch_face_paint_color);
        } else if (i == 1) {
            bVar.j.setImageResource(R$drawable.watch_face_hand_paint_line);
            bVar.k.setVisibility(8);
            bVar.l.setText(R$string.watch_face_paint_brush);
        } else {
            int i2 = this.m;
            if (i2 != 0) {
                bVar.j.setImageResource(i2);
            }
            bVar.k.setVisibility(8);
            bVar.l.setText(R$string.watch_face_paint_shape);
        }
        bVar.m.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.go8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(i, bVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(this.i.inflate(R$layout.watch_face_hand_paint_tab_select, viewGroup, false));
    }

    public void t() {
        wn8.a().c(this);
    }

    public final /* synthetic */ void u(int i, b bVar, View view) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        bVar.i.setVisibility(0);
        a aVar = this.j;
        if (aVar != null) {
            aVar.r9(i);
        }
        notifyDataSetChanged();
    }

    public void v(a aVar) {
        this.j = aVar;
    }
}
