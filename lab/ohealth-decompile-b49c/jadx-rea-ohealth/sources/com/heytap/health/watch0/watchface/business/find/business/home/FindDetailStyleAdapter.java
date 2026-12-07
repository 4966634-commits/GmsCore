package com.heytap.health.watch0.watchface.business.find.business.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.business.main.bean.FindDetailStyleBean;
import com.oplus.aiunit.vision.hf8;
import java.util.List;

/* loaded from: classes2.dex */
public class FindDetailStyleAdapter extends RecyclerView.Adapter<a> {
    public List<FindDetailStyleBean> i;
    public Context j;

    public class a extends RecyclerView.ViewHolder {
        public FrameLayout i;
        public ImageView j;

        public a(@NonNull View view) {
            super(view);
            this.i = (FrameLayout) view.findViewById(R$id.fl_item);
            this.j = (ImageView) view.findViewById(R$id.iv_watch_face);
        }
    }

    public FindDetailStyleAdapter(Context context, List<FindDetailStyleBean> list) {
        this.j = context;
        this.i = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<FindDetailStyleBean> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        hf8.c(this.j, null, this.i.get(i).getStyleImgUrl(), aVar.j, R$drawable.watch_face_default_bg);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(getItemCount() == 6 ? R$layout.watch_face_op_item_find_style_small : R$layout.watch_face_op_item_find_style, viewGroup, false));
    }
}
