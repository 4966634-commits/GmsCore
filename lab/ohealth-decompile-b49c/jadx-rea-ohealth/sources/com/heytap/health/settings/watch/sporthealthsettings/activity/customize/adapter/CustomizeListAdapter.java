package com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.sok;
import com.oplus.aiunit.vision.ufd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomizeListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<CustomizeNameBean> i = new ArrayList();
    public String j;
    public ufd<CustomizeNameBean> k;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public final TextView i;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_customizelist_item);
        }
    }

    public CustomizeListAdapter(String str) {
        this.j = str;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.i.get(i).getType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 1) {
            TextView textView = (TextView) viewHolder.itemView.findViewById(R$id.tv_tip);
            if ("data_from_watch".equals(this.j)) {
                textView.setText(R$string.settings_customize_sport_list_empty_new);
                return;
            } else {
                textView.setText(R$string.settings_customize_sport_empty_new);
                return;
            }
        }
        CustomizeNameBean customizeNameBean = this.i.get(i);
        b bVar = (b) viewHolder;
        String name = customizeNameBean.getName();
        if (ch4.m(name)) {
            String strA = sok.a(customizeNameBean.getStyle());
            if (!TextUtils.isEmpty(strA)) {
                name = strA;
            }
        }
        bVar.i.setText(name);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customizelist_item_empty, viewGroup, false));
        }
        final b bVar = new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_customizelist_item, viewGroup, false));
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ih4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(bVar, view);
            }
        });
        return bVar;
    }

    public void setOnItemClickListener(ufd<CustomizeNameBean> ufdVar) {
        this.k = ufdVar;
    }

    public List<CustomizeNameBean> t() {
        return this.i;
    }

    public final /* synthetic */ void u(RecyclerView.ViewHolder viewHolder, View view) {
        if (this.k != null) {
            int layoutPosition = viewHolder.getLayoutPosition();
            this.k.V8(layoutPosition, this.i.get(layoutPosition));
        }
    }

    public void v(List<CustomizeNameBean> list) {
        this.i = list;
        notifyDataSetChanged();
    }
}
