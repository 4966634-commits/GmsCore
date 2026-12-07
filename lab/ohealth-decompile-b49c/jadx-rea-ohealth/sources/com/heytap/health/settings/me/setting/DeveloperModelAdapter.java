package com.heytap.health.settings.me.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class DeveloperModelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Integer> i = new ArrayList();
    public b j;
    public WeakReference<Context> k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ RecyclerView.ViewHolder i;

        public a(RecyclerView.ViewHolder viewHolder) {
            this.i = viewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DeveloperModelAdapter.this.j == null || this.i.getAdapterPosition() == -1) {
                return;
            }
            DeveloperModelAdapter.this.j.a(this.i.getAdapterPosition());
        }
    }

    public interface b {
        void a(int i);
    }

    public DeveloperModelAdapter(Context context) {
        this.k = new WeakReference<>(context);
        for (int i = 0; i < 5; i++) {
            this.i.add(Integer.valueOf(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Integer> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        viewHolder.itemView.setOnClickListener(new a(viewHolder));
        SettingAdapterSettingHolder settingAdapterSettingHolder = (SettingAdapterSettingHolder) viewHolder;
        if (i == 0) {
            settingAdapterSettingHolder.i.setText(R$string.settings_unit_of_measure);
            return;
        }
        if (i == 1) {
            settingAdapterSettingHolder.i.setText(R$string.settings_map_switch);
            return;
        }
        if (i == 2) {
            settingAdapterSettingHolder.i.setText(R$string.settings_medal_debug);
        } else if (i == 3) {
            settingAdapterSettingHolder.i.setText("运动调试");
        } else {
            if (i != 4) {
                return;
            }
            settingAdapterSettingHolder.i.setText("插入数据");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new SettingAdapterSettingHolder(LayoutInflater.from(this.k.get()).inflate(R$layout.settings_agreeprivacyclean_item, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.j = bVar;
    }
}
