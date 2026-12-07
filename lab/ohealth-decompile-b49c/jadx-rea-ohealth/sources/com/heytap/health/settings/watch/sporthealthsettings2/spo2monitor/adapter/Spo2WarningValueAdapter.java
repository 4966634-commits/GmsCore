package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.oplus.aiunit.vision.lxj;
import java.util.List;

/* loaded from: classes11.dex */
public class Spo2WarningValueAdapter extends RecyclerView.Adapter<ViewHolder> {
    public List<lxj> i;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public RadioButton j;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_spo2_value);
            this.j = (RadioButton) view.findViewById(R$id.cb_select);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ayj
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.H(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void H(View view) {
            Spo2WarningValueAdapter.this.v(getLayoutPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NotifyDataSetChanged"})
    public void v(int i) {
        int i2 = 0;
        while (i2 < this.i.size()) {
            this.i.get(i2).c(i2 == i);
            i2++;
        }
        notifyDataSetChanged();
        this.i.get(i);
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<lxj> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        if (this.i != null) {
            viewHolder.i.setText(this.i.get(i).a() + "%");
            viewHolder.j.setChecked(this.i.get(i).b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.setting_item_spo2_warning, viewGroup, false));
    }
}
