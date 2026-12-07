package com.heytap.health.band.settings.sporthealthsetting.raisewrist;

import android.content.Context;
import android.content.res.Resources;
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
import com.oplus.aiunit.vision.okf;
import com.oplus.aiunit.vision.rdn;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class RaiseWirstAdapter extends RecyclerView.Adapter<b> {
    public final Context i;
    public c j;
    public ArrayList<okf> k = new ArrayList<>();

    public class a implements COUISwitch.d {
        public final /* synthetic */ okf a;

        public a(okf okfVar) {
            this.a = okfVar;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (RaiseWirstAdapter.this.j != null) {
                RaiseWirstAdapter.this.j.g(this.a.b(), !this.a.g());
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

    public RaiseWirstAdapter(Context context) {
        this.i = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return !this.k.get(i).e() ? 1 : 0;
    }

    public void setOnItemClickListener(c cVar) {
        this.j = cVar;
    }

    public final /* synthetic */ void u(okf okfVar, View view) {
        c cVar = this.j;
        if (cVar != null) {
            cVar.a(okfVar.b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i) throws Resources.NotFoundException {
        if (getItemViewType(i) == 1) {
            final okf okfVar = this.k.get(i);
            if (TextUtils.isEmpty(okfVar.c())) {
                bVar.i.setVisibility(8);
            } else {
                bVar.i.setVisibility(0);
                bVar.i.setText(okfVar.c());
            }
            if (TextUtils.isEmpty(okfVar.a())) {
                bVar.j.setVisibility(8);
            } else {
                bVar.j.setVisibility(0);
                bVar.j.setText(okfVar.a());
            }
            if (okfVar.d() == -1) {
                bVar.k.setVisibility(8);
                bVar.m.setVisibility(8);
            } else {
                bVar.k.setVisibility(0);
                bVar.m.setVisibility(0);
                bVar.k.setText(rdn.a(okfVar.d()));
            }
            bVar.l.setLoadingStyle(true);
            if (okfVar.h()) {
                if (bVar.l.v()) {
                    bVar.l.H();
                }
                bVar.l.setVisibility(0);
                bVar.l.setOnLoadingStateChangedListener(new a(okfVar));
                if (okfVar.g() != bVar.l.isChecked()) {
                    bVar.l.toggle();
                }
            } else {
                if (bVar.l.v()) {
                    bVar.l.H();
                }
                bVar.l.setVisibility(8);
            }
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nkf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(okfVar, view);
                }
            });
            if (okfVar.f()) {
                bVar.n.setVisibility(8);
            } else {
                bVar.n.setVisibility(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i, @NonNull List<Object> list) {
        if (list == null || list.isEmpty()) {
            super.onBindViewHolder(bVar, i, list);
        } else {
            bVar.l.setLoadingStyle(true);
            bVar.l.H();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 0 ? new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_more_settings_item_divider, viewGroup, false)) : new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_sport_health_settings_item_secondery, viewGroup, false));
    }

    public void y(ArrayList<okf> arrayList) {
        this.k.clear();
        this.k.addAll(arrayList);
        notifyDataSetChanged();
    }
}
