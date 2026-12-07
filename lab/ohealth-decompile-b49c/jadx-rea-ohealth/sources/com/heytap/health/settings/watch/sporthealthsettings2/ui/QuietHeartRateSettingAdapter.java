package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.sporthealth.blib.weiget.COUISwitchEx;
import com.oplus.aiunit.vision.j7i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class QuietHeartRateSettingAdapter extends RecyclerView.Adapter<b> {
    public final Context i;
    public ArrayList<j7i> j;

    public class a implements COUISwitch.d {
        public final /* synthetic */ int a;
        public final /* synthetic */ j7i b;

        public a(int i, j7i j7iVar) {
            this.a = i;
            this.b = j7iVar;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            QuietHeartRateSettingAdapter.t(QuietHeartRateSettingAdapter.this);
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
        public View n;

        public b(@NonNull View view) {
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

    public interface c {
    }

    public static /* bridge */ /* synthetic */ c t(QuietHeartRateSettingAdapter quietHeartRateSettingAdapter) {
        quietHeartRateSettingAdapter.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(int i, View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.j.size();
    }

    public void setOnItemClickListener(c cVar) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, final int i) throws Resources.NotFoundException {
        j7i j7iVar = this.j.get(i);
        bVar.i.setText(j7iVar.b());
        if (TextUtils.isEmpty(j7iVar.a())) {
            bVar.j.setVisibility(8);
        } else {
            bVar.j.setVisibility(0);
            bVar.j.setText(j7iVar.a());
        }
        if (TextUtils.isEmpty(j7iVar.c())) {
            bVar.k.setVisibility(8);
            bVar.m.setVisibility(8);
        } else {
            bVar.k.setVisibility(0);
            bVar.m.setVisibility(0);
            bVar.k.setText(this.i.getString(R$string.settings_watch_high_rate_value, Integer.valueOf(j7iVar.d())));
        }
        if (j7iVar.g()) {
            COUISwitchEx.INSTANCE.a(bVar.l);
            bVar.l.setOnLoadingStateChangedListener(new a(i, j7iVar));
            if (j7iVar.f() != bVar.l.isChecked()) {
                bVar.l.toggle();
            }
        } else {
            bVar.l.setVisibility(8);
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gkf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.u(i, view);
                }
            });
        }
        if (j7iVar.e()) {
            bVar.n.setVisibility(8);
        } else {
            bVar.n.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull b bVar, int i, @NonNull List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(bVar, i, list);
        } else {
            COUISwitchEx.INSTANCE.a(bVar.l);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_device_sport_health_setting_item_secondery, viewGroup, false));
    }
}
