package com.heytap.health.settings.me.datashare;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.settings2.SettingAdapterSwitchHolder;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k05;
import java.lang.ref.WeakReference;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class DataShareAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final String m = "DataShareAdapter";
    public b i;
    public WeakReference<Context> j;
    public List<k05> k;
    public int l;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        @NotNull
        public String toString() {
            return super.toString();
        }
    }

    public interface b {
        void a(int i);
    }

    public DataShareAdapter(Context context, List<k05> list) {
        this.j = new WeakReference<>(context);
        this.k = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<k05> list = this.k;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.k.get(i).d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull final RecyclerView.ViewHolder viewHolder, final int i) {
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j05
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(viewHolder, i, view);
            }
        });
        if (viewHolder.getItemViewType() == 0) {
            DataShareSettingHolder dataShareSettingHolder = (DataShareSettingHolder) viewHolder;
            k05 k05Var = this.k.get(i);
            dataShareSettingHolder.i.setText(k05Var.c());
            dataShareSettingHolder.j.setText(k05Var.b());
            dataShareSettingHolder.l.setVisibility(k05Var.e() ? 0 : 8);
            dataShareSettingHolder.l.setPointNumber(this.l);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 0 ? new DataShareSettingHolder(LayoutInflater.from(this.j.get()).inflate(R$layout.setting_data_share_item_nome, viewGroup, false)) : i == 1 ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_data_share_line_item, viewGroup, false)) : new SettingAdapterSwitchHolder(LayoutInflater.from(this.j.get()).inflate(R$layout.settings_data_share_switch_item, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.i = bVar;
    }

    public void t(List<k05> list) {
        if (list.get(0).d() == 1) {
            list.remove(0);
        }
    }

    public List<k05> u() {
        return this.k;
    }

    public final /* synthetic */ void v(RecyclerView.ViewHolder viewHolder, int i, View view) {
        if (this.i == null || viewHolder.getAdapterPosition() == -1) {
            return;
        }
        f2b.c(m, "onClick : " + i);
        this.i.a(viewHolder.getAdapterPosition());
    }

    public void w(k05 k05Var) {
        List<k05> list = this.k;
        if (list != null) {
            notifyItemChanged(list.indexOf(k05Var));
        }
    }

    public void x(List<k05> list) {
        List<k05> list2 = this.k;
        if (list2 == null) {
            this.k = list;
        } else {
            list2.clear();
            this.k.addAll(list);
        }
        t(this.k);
        notifyDataSetChanged();
    }
}
