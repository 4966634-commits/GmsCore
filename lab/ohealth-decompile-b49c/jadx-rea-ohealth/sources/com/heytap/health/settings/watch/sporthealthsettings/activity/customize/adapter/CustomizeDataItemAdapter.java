package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.device_settings.impl.R$color;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeDataBean;
import com.oplus.aiunit.vision.ato;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ur5;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomizeDataItemAdapter extends RecyclerView.Adapter<a> {
    public final List<CustomizeDataBean> i = new LinkedList();
    public final Boolean j;

    public static class a extends RecyclerView.ViewHolder {
        public final View i;
        public final View j;
        public final TextView k;

        public a(@NonNull View view) {
            super(view);
            if (view.isForceDarkAllowed()) {
                view.setForceDarkAllowed(false);
            }
            this.k = (TextView) view.findViewById(R$id.tv_title);
            this.j = view.findViewById(R$id.view_lin1);
            this.i = view.findViewById(R$id.view_lin2);
        }
    }

    public CustomizeDataItemAdapter(String str) {
        this.j = (Boolean) ur5.e(str).a(new ato());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    public void s(List<CustomizeDataBean> list) {
        this.i.clear();
        this.i.addAll(list);
        Iterator<CustomizeDataBean> it = this.i.iterator();
        while (it.hasNext()) {
            if (!it.next().isAdd()) {
                it.remove();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (CustomizeDataBean customizeDataBean : this.i) {
            if (customizeDataBean.isAdd()) {
                sb.append(ch4.e(-1).get(Integer.valueOf(customizeDataBean.getType())));
                sb.append("\n");
            }
        }
        f2b.c("CustomizeDataItemAdapter", "data:" + ((Object) sb));
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i) throws IllegalArgumentException {
        int i2;
        int i3;
        int i4;
        int i5;
        CustomizeDataBean customizeDataBean = this.i.get(i);
        if (i == 0) {
            i2 = R$color.settings_customize_firstTitleColor;
            i3 = R$color.settings_customize_firstLineColor;
            i4 = 20;
            i5 = 14;
        } else {
            i2 = R$color.settings_customize_defaultTitleColor;
            i3 = R$color.settings_customize_defaultLineColor;
            i4 = 12;
            i5 = 8;
        }
        String str = ch4.e(-1).get(Integer.valueOf(customizeDataBean.getType()));
        TextView textView = aVar.k;
        if (this.j.booleanValue()) {
            textView.setGravity(17);
        }
        textView.setText(str);
        textView.setTextSize(i4);
        textView.setTextColor(ContextCompat.getColor(aVar.itemView.getContext(), i2));
        textView.setMaxLines(1);
        TextViewCompat.setAutoSizeTextTypeUniformWithConfiguration(textView, i5, i4, 1, 2);
        aVar.j.setBackgroundResource(i3);
        aVar.i.setBackgroundResource(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customize_item_data, viewGroup, false));
    }
}
