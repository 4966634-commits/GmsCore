package com.heytap.health.settings.watch.preferences;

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
import com.oplus.aiunit.vision.yue;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class PreferenceAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public d i;
    public List<yue> j;

    public class a implements COUISwitch.d {
        public final /* synthetic */ yue a;

        public a(yue yueVar) {
            this.a = yueVar;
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

    public class b implements COUISwitch.d {
        public final /* synthetic */ yue a;

        public b(yue yueVar) {
            this.a = yueVar;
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

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public COUISwitch l;
        public View m;
        public LinearLayout n;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            this.k = (TextView) view.findViewById(R$id.tv_value);
            COUISwitch cOUISwitch = (COUISwitch) view.findViewById(R$id.cswitch);
            this.l = cOUISwitch;
            cOUISwitch.setLoadingStyle(true);
            this.m = view.findViewById(R$id.iv_jump_indicator);
            this.n = (LinearLayout) view.findViewById(R$id.ll_container);
        }
    }

    public interface d {
        void a(int i);

        void g(int i, boolean z);
    }

    public PreferenceAdapter(List<yue> list) {
        new ArrayList();
        this.j = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        final yue yueVar = this.j.get(i);
        c cVar = (c) viewHolder;
        cVar.k.setVisibility(8);
        cVar.m.setVisibility(0);
        if (TextUtils.isEmpty(yueVar.c())) {
            cVar.i.setVisibility(8);
        } else {
            cVar.i.setVisibility(0);
            cVar.i.setText(yueVar.c());
        }
        if (TextUtils.isEmpty(yueVar.a())) {
            cVar.j.setVisibility(8);
        } else {
            cVar.j.setVisibility(0);
            cVar.j.setText(yueVar.a());
        }
        if (yueVar.f()) {
            cVar.m.setVisibility(8);
            if (cVar.l.v()) {
                cVar.l.H();
            }
            cVar.l.setVisibility(0);
            cVar.l.setOnLoadingStateChangedListener(new a(yueVar));
            if (yueVar.e() != cVar.l.isChecked()) {
                cVar.l.setChecked(yueVar.e());
            }
        } else {
            if (cVar.l.v()) {
                cVar.l.H();
            }
            cVar.l.setVisibility(8);
        }
        cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wue
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(yueVar, view);
            }
        });
        if (yueVar.d()) {
            cVar.n.setVisibility(8);
        } else {
            cVar.n.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_sport_health_settings_item_secondery, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder viewHolder) {
        ((c) viewHolder).l.H();
        super.onViewDetachedFromWindow(viewHolder);
    }

    public void setOnItemClickListener(d dVar) {
        this.i = dVar;
    }

    public final /* synthetic */ void u(yue yueVar, View view) {
        d dVar = this.i;
        if (dVar != null) {
            dVar.a(yueVar.b());
        }
    }

    public void v(yue yueVar) {
        int size = this.j.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (this.j.get(i).b() == yueVar.b()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.j.set(i, yueVar);
            notifyItemChanged(i, 1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(viewHolder, i, list);
            return;
        }
        c cVar = (c) viewHolder;
        yue yueVar = this.j.get(i);
        if (getItemViewType(i) == 3) {
            if (cVar.l.v()) {
                cVar.l.H();
            }
            if (yueVar.e() != cVar.l.isChecked()) {
                cVar.l.setChecked(yueVar.e());
            }
            cVar.l.setOnLoadingStateChangedListener(new b(yueVar));
            return;
        }
        super.onBindViewHolder(viewHolder, i, list);
    }
}
