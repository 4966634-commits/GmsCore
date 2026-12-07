package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.adapter;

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
import com.oplus.aiunit.vision.gmg;
import java.util.List;

/* loaded from: classes11.dex */
public class SportRecordTypeValueAdapter extends RecyclerView.Adapter<ViewHolder> {
    public List<gmg> i;

    public class ViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public RadioButton j;

        public ViewHolder(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_value);
            this.j = (RadioButton) view.findViewById(R$id.cb_select);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wnk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.i.H(view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void H(View view) {
            SportRecordTypeValueAdapter.this.v(getLayoutPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<gmg> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull ViewHolder viewHolder, int i) {
        List<gmg> list = this.i;
        if (list != null) {
            viewHolder.i.setText(list.get(i).a());
            viewHolder.j.setChecked(this.i.get(i).b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.setting_item_sport_record_type, viewGroup, false));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void v(int i) {
        int i2 = 0;
        while (i2 < this.i.size()) {
            this.i.get(i2).c(i2 == i);
            i2++;
        }
        notifyDataSetChanged();
        this.i.get(i);
        throw null;
    }
}
