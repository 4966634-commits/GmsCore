package com.heytap.health.watchpair.watchconnect.pair.pair;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.k6e;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public class DeviceListAdapter extends RecyclerView.Adapter<b> {
    public List<k6e> i = new ArrayList();
    public a j;

    public interface a {
        void a(View view, int i);
    }

    public class b extends RecyclerView.ViewHolder {
        public TextView i;

        public class a implements View.OnClickListener {
            public final /* synthetic */ DeviceListAdapter i;

            public a(DeviceListAdapter deviceListAdapter) {
                this.i = deviceListAdapter;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceListAdapter.this.j != null) {
                    DeviceListAdapter.this.j.a(view, b.this.getLayoutPosition());
                }
            }
        }

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.name);
            view.setOnClickListener(new a(DeviceListAdapter.this));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<k6e> list = this.i;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public k6e t(int i) {
        List<k6e> list = this.i;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.i.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i) {
        k6e k6eVar = this.i.get(i);
        gp4.a("Debug.DeviceListAdapter", "device list show name " + k6eVar.b());
        bVar.i.setText(k6eVar.b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.device_element, viewGroup, false));
    }

    public void w(a aVar) {
        this.j = aVar;
    }

    public void x(Set<k6e> set) {
        this.i.clear();
        if (set != null) {
            this.i.addAll(set);
            gp4.a("Debug.DeviceListAdapter", "size : " + set.size());
        }
        notifyDataSetChanged();
    }
}
