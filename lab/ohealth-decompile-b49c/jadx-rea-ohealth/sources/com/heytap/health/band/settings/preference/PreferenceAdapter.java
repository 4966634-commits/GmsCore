package com.heytap.health.band.settings.preference;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.oplus.aiunit.vision.zue;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class PreferenceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public c i;
    public List<zue> j = new ArrayList();

    public class a implements COUISwitch.d {
        public final /* synthetic */ zue a;

        public a(zue zueVar) {
            this.a = zueVar;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (PreferenceAdapter.this.i != null) {
                PreferenceAdapter.this.i.g(this.a.b(), !this.a.e());
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public COUISwitch l;
        public View m;
        public LinearLayout n;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            this.k = (TextView) view.findViewById(R$id.tv_value);
            this.l = (COUISwitch) view.findViewById(R$id.cswitch);
            this.m = view.findViewById(R$id.iv_jump_indicator);
            this.n = (LinearLayout) view.findViewById(R$id.ll_container);
        }
    }

    public interface c {
        void a(int i);

        void g(int i, boolean z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        final zue zueVar = this.j.get(i);
        b bVar = (b) viewHolder;
        bVar.k.setVisibility(8);
        bVar.m.setVisibility(0);
        if (TextUtils.isEmpty(zueVar.c())) {
            bVar.i.setVisibility(8);
        } else {
            bVar.i.setVisibility(0);
            bVar.i.setText(zueVar.c());
        }
        if (TextUtils.isEmpty(zueVar.a())) {
            bVar.j.setVisibility(8);
        } else {
            bVar.j.setVisibility(0);
            bVar.j.setText(zueVar.a());
        }
        bVar.l.setLoadingStyle(true);
        if (zueVar.f()) {
            bVar.m.setVisibility(8);
            if (bVar.l.v()) {
                bVar.l.H();
            }
            bVar.l.setVisibility(0);
            bVar.l.setOnLoadingStateChangedListener(new a(zueVar));
            if (zueVar.e() != bVar.l.isChecked()) {
                bVar.l.setChecked(zueVar.e());
            }
        } else {
            if (bVar.l.v()) {
                bVar.l.H();
            }
            bVar.l.setVisibility(8);
        }
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(zueVar, view);
            }
        });
        if (zueVar.d()) {
            bVar.n.setVisibility(8);
        } else {
            bVar.n.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_sport_health_settings_item_secondery, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        ((b) viewHolder).l.H();
        super.onViewDetachedFromWindow(viewHolder);
    }

    public void setOnItemClickListener(c cVar) {
        this.i = cVar;
    }

    public final /* synthetic */ void u(zue zueVar, View view) {
        c cVar = this.i;
        if (cVar != null) {
            cVar.a(zueVar.b());
        }
    }

    public void v(List<zue> list) {
        this.j.clear();
        this.j.addAll(list);
        notifyDataSetChanged();
    }

    public void w(zue zueVar) {
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.j.get(i).b() == zueVar.b()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.j.set(i, zueVar);
            notifyItemChanged(i);
        }
    }
}
