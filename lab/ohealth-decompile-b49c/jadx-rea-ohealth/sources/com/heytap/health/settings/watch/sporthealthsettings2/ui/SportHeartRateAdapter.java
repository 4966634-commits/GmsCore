package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.j7i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class SportHeartRateAdapter extends RecyclerView.Adapter<c> {
    public final Context i;
    public final ArrayList<j7i> j;

    public class a implements COUISwitch.d {
        public final /* synthetic */ int a;
        public final /* synthetic */ j7i b;

        public a(int i, j7i j7iVar) {
            this.a = i;
            this.b = j7iVar;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            SportHeartRateAdapter.t(SportHeartRateAdapter.this);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public class b implements CompoundButton.OnCheckedChangeListener {
        public b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            dxg.h("630308", z ? "0" : "1");
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public TextView k;
        public COUISwitch l;
        public View m;
        public View n;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            this.k = (TextView) view.findViewById(R$id.tv_value);
            COUISwitch cOUISwitch = (COUISwitch) view.findViewById(R$id.cswitch);
            this.l = cOUISwitch;
            cOUISwitch.setLoadingStyle(true);
            this.m = view.findViewById(R$id.iv_jump_indicator);
            this.n = view.findViewById(R$id.ll_container);
        }
    }

    public interface d {
    }

    public static /* bridge */ /* synthetic */ d t(SportHeartRateAdapter sportHeartRateAdapter) {
        sportHeartRateAdapter.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    public void setOnItemClickListener(d dVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull c cVar, final int i) throws Resources.NotFoundException {
        j7i j7iVar = this.j.get(i);
        cVar.i.setText(j7iVar.b());
        if (TextUtils.isEmpty(j7iVar.a())) {
            cVar.j.setVisibility(8);
        } else {
            cVar.j.setVisibility(0);
            cVar.j.setText(j7iVar.a());
        }
        if (j7iVar.d() == -1) {
            cVar.k.setVisibility(8);
            cVar.m.setVisibility(8);
        } else {
            cVar.k.setVisibility(0);
            cVar.m.setVisibility(0);
            cVar.k.setText(this.i.getString(R$string.settings_watch_high_rate_value, Integer.valueOf(j7iVar.d())));
        }
        if (j7iVar.g()) {
            COUISwitchEx.INSTANCE.a(cVar.l);
            cVar.l.setOnLoadingStateChangedListener(new a(i, j7iVar));
            if (j7iVar.f() != cVar.l.isChecked()) {
                cVar.l.toggle();
            }
            cVar.l.setOnCheckedChangeListener(new b());
        } else {
            cVar.l.setVisibility(8);
            cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vck
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(i, view);
                }
            });
        }
        if (j7iVar.e()) {
            cVar.n.setVisibility(8);
        } else {
            cVar.n.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull c cVar, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(cVar, i, list);
        } else {
            COUISwitchEx.INSTANCE.a(cVar.l);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public c onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_device_sport_health_setting_item_secondery, viewGroup, false));
    }
}
