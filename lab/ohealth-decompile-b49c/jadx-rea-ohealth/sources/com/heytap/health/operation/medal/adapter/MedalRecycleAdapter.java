package com.heytap.health.operation.medal.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.operation.R$color;
import com.heytap.health.operation.R$drawable;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.medal.bean.MedalAllListBean;
import com.heytap.health.operation.medal.holder.MedalViewHeaderHolder;
import com.heytap.health.operation.medal.holder.MedalViewItemHolder;
import com.heytap.health.operation.medal.holder.MedalViewTitleHolder;
import com.heytap.health.operations.bean.MedalListBean;
import com.oplus.aiunit.vision.cao;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.xyg;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class MedalRecycleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context i;
    public ArrayList<Object> j;

    public MedalRecycleAdapter(Context context, ArrayList<Object> arrayList) {
        this.i = context;
        this.j = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 2;
        }
        int i2 = i - 1;
        if (this.j.get(i2) instanceof MedalAllListBean) {
            return 0;
        }
        return this.j.get(i2) instanceof MedalListBean ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 0) {
            MedalViewTitleHolder medalViewTitleHolder = (MedalViewTitleHolder) viewHolder;
            f2b.u("lil---MRA", "MedalBean-----" + this.j.size() + "------" + i);
            StringBuilder sb = new StringBuilder();
            sb.append("MedalBean-----");
            int i2 = i - 1;
            sb.append(((MedalAllListBean) this.j.get(i2)).getMedalNameZN());
            f2b.u("lil---MRA", sb.toString());
            medalViewTitleHolder.i.setText(((MedalAllListBean) this.j.get(i2)).getMedalNameEN());
            medalViewTitleHolder.j.setText(((MedalAllListBean) this.j.get(i2)).getMedalNameZN());
            return;
        }
        if (itemViewType != 1) {
            return;
        }
        MedalViewItemHolder medalViewItemHolder = (MedalViewItemHolder) viewHolder;
        f2b.u("lil---MRA", "MedalBean.MedalItem-----" + this.j.size() + "------" + i);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("MedalBean.MedalItem-----");
        int i3 = i - 1;
        sb2.append(((MedalListBean) this.j.get(i3)).getName());
        f2b.u("lil---MRA", sb2.toString());
        medalViewItemHolder.j.setText(((MedalListBean) this.j.get(i3)).getName());
        int getResult = ((MedalListBean) this.j.get(i3)).getGetResult();
        xyg xygVar = new xyg();
        int i4 = R$drawable.operation_medal_bitmap;
        xyg xygVarJ = xygVar.d0(i4).j(i4);
        if (getResult == 0) {
            m3a.i(this.i, ((MedalListBean) this.j.get(i3)).getGrayImageUrl(), medalViewItemHolder.i, xygVarJ);
            medalViewItemHolder.j.setTextColor(this.i.getResources().getColor(R$color.operation_medal_detail_context_color));
        } else {
            m3a.i(this.i, ((MedalListBean) this.j.get(i3)).getImageUrl(), medalViewItemHolder.i, xygVarJ);
            medalViewItemHolder.j.setTextColor(this.i.getResources().getColor(R$color.operation_medal_black));
        }
        if (!cao.k((MedalListBean) this.j.get(i3))) {
            medalViewItemHolder.k.setVisibility(8);
        } else {
            medalViewItemHolder.k.setPointMode(1);
            medalViewItemHolder.k.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new MedalViewTitleHolder(LayoutInflater.from(this.i).inflate(R$layout.operation_medal_item_title, viewGroup, false));
        }
        if (i == 1) {
            return new MedalViewItemHolder(this.i, LayoutInflater.from(this.i).inflate(R$layout.operation_medal_item, viewGroup, false), this.j);
        }
        if (i != 2) {
            return null;
        }
        return new MedalViewHeaderHolder(new View(this.i));
    }

    public void s(ArrayList<Object> arrayList) {
        this.j = arrayList;
        notifyDataSetChanged();
    }
}
