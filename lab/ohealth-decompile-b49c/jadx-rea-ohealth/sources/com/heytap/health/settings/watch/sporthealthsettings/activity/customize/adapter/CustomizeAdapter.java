package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.CustomizeLayoutManager;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.oplus.aiunit.vision.ato;
import com.oplus.aiunit.vision.cg4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ufd;
import com.oplus.aiunit.vision.ur5;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomizeAdapter extends RecyclerView.Adapter<a> {
    public int j;
    public String k;
    public final Boolean m;
    public ufd<CustomizeBean> n;
    public List<CustomizeBean> i = new ArrayList();
    public final int l = oth.a(BaseApplication.a(), 15.0f);

    public static class a extends RecyclerView.ViewHolder {
        public final TextView i;
        public final RecyclerView j;

        public a(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_customize_item_tip);
            this.j = (RecyclerView) view.findViewById(R$id.rv_customize_item);
        }
    }

    public CustomizeAdapter(String str) {
        this.k = str;
        this.m = (Boolean) ur5.e(str).a(new ato());
    }

    private boolean u() {
        return this.j == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void setOnItemClickListener(ufd<CustomizeBean> ufdVar) {
        this.n = ufdVar;
    }

    public List<CustomizeBean> t() {
        return this.i;
    }

    public final /* synthetic */ void v(a aVar, View view) {
        if (this.n != null) {
            int layoutPosition = aVar.getLayoutPosition();
            this.n.V8(layoutPosition, this.i.get(layoutPosition));
        }
    }

    public void w(List<CustomizeBean> list, int i) {
        this.i = list;
        this.j = i;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) {
        CustomizeBean customizeBean = this.i.get(i);
        customizeBean.setIndex(i + 1);
        String string = ((Boolean) ur5.e(this.k).a(new cg4())).booleanValue() ? String.format(BaseApplication.a().getString(R$string.settings_customize_sport_page), Integer.valueOf(customizeBean.getIndex())) : BaseApplication.a().getString(R$string.settings_customize_sport_adddata_new);
        if (u()) {
            aVar.itemView.setBackgroundResource(R$drawable.settings_customize_bggray_18r);
            aVar.itemView.setPadding(0, 0, 0, this.l);
            aVar.i.setVisibility(8);
        } else {
            aVar.itemView.setBackground(null);
            aVar.itemView.setPadding(0, 0, 0, 0);
            aVar.i.setVisibility(0);
        }
        aVar.i.setText(string);
        aVar.itemView.setTag(customizeBean);
        aVar.j.setLayoutManager(new CustomizeLayoutManager(this.k));
        CustomizeDataItemAdapter customizeDataItemAdapter = new CustomizeDataItemAdapter(this.k);
        aVar.j.setAdapter(customizeDataItemAdapter);
        customizeDataItemAdapter.s(customizeBean.getCustomizeDataBeans());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        final a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customize_item, viewGroup, false));
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(aVar, view);
            }
        });
        if (this.m.booleanValue()) {
            ViewGroup.LayoutParams layoutParams = aVar.j.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = layoutParams.height;
            }
            aVar.j.setPaddingRelative(aVar.j.getPaddingStart(), aVar.j.getPaddingTop() / 2, aVar.j.getPaddingEnd(), aVar.j.getPaddingBottom());
            aVar.j.setBackgroundResource(R$drawable.device_settings_customize_data_bg);
        }
        return aVar;
    }

    public void z(int i) {
        this.j = i;
        notifyDataSetChanged();
    }
}
