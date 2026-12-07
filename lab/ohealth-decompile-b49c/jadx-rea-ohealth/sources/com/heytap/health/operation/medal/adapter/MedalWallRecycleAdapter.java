package com.heytap.health.operation.medal.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.operation.R$drawable;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.medal.holder.MedalWallItemHolder;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.xyg;
import java.util.List;

/* loaded from: classes10.dex */
public class MedalWallRecycleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context i;
    public List<MedalListBean> j;

    public MedalWallRecycleAdapter(Context context, List<MedalListBean> list) {
        this.i = context;
        this.j = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MedalWallItemHolder medalWallItemHolder = (MedalWallItemHolder) viewHolder;
        medalWallItemHolder.j.setText(this.j.get(i).getName());
        xyg xygVar = new xyg();
        int i2 = R$drawable.operation_medal_bitmap;
        m3a.i(this.i, this.j.get(i).getImageUrl(), medalWallItemHolder.i, xygVar.d0(i2).j(i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new MedalWallItemHolder(this.i, LayoutInflater.from(this.i).inflate(R$layout.operation_medal_item, viewGroup, false));
    }
}
