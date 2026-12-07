package com.heytap.health.watch0.watchface.business.online.business;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.oplus.aiunit.vision.hf8;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceOnlineDetailStyleAdapter extends RecyclerView.Adapter<a> {
    public Context i;
    public List<String> j;

    public class a extends RecyclerView.ViewHolder {
        public ImageView i;

        public a(@NonNull View view) {
            super(view);
            this.i = (ImageView) view.findViewById(R$id.iv_watch_face);
        }
    }

    public WatchFaceOnlineDetailStyleAdapter(Context context, List<String> list) {
        this.i = context;
        this.j = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        hf8.c(this.i, null, this.j.get(i), aVar.i, R$drawable.watch_face_rs_default_bg);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(getItemCount() >= 5 ? R$layout.watch_face_op_item_online_find_style_small : R$layout.watch_face_op_item_online_find_style, viewGroup, false));
    }
}
