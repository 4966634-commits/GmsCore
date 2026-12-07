package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.adapter;

import android.annotation.SuppressLint;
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
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jyk;
import java.util.List;

/* loaded from: classes11.dex */
public class AutoRecognizeSportAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public jyk i;
    public String j;
    public final List<c> k;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        public String toString() {
            return super.toString();
        }
    }

    public class b implements COUISwitch.d {
        public final /* synthetic */ COUISwitch a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        public b(COUISwitch cOUISwitch, int i, boolean z, int i2) {
            this.a = cOUISwitch;
            this.b = i;
            this.c = z;
            this.d = i2;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            AutoRecognizeSportAdapter.t(AutoRecognizeSportAdapter.this);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static class c {
        public final int a;
        public String b;
    }

    public interface d {
    }

    public static class e extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;
        public COUISwitch k;

        public e(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_des);
            COUISwitch cOUISwitch = (COUISwitch) view.findViewById(R$id.cswitch);
            this.k = cOUISwitch;
            cOUISwitch.setLoadingStyle(true);
        }

        public void G() {
            this.k.setClickable(true);
            this.k.setEnabled(true);
            COUISwitchEx.INSTANCE.a(this.k);
        }
    }

    public static class f extends RecyclerView.ViewHolder {
        public TextView i;

        public f(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.title_category);
        }

        public void G(String str) {
            this.i.setText(str);
        }
    }

    public static /* bridge */ /* synthetic */ d t(AutoRecognizeSportAdapter autoRecognizeSportAdapter) {
        autoRecognizeSportAdapter.getClass();
        return null;
    }

    public final void A(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportRideEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportRideEnable(), this.i.getSportRideRecordType());
            w(eVar.j, i, this.i.getSportRideEnable(), this.i.getSportRideRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_ride);
    }

    public final void B(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportRowingEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportRowingEnable(), this.i.getSportRowingRecordType());
            w(eVar.j, i, this.i.getSportRowingEnable(), this.i.getSportRowingRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_rowing);
    }

    public final void C(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportRunEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportRunEnable(), this.i.getSportRunRecordType());
            w(eVar.j, i, this.i.getSportRunEnable(), this.i.getSportRunRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_run);
    }

    public final void D(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportSwimEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportSwimEnable(), this.i.getSportSwimRecordType());
            w(eVar.j, i, this.i.getSportSwimEnable(), this.i.getSportSwimRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_swim);
    }

    public final void E(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportWalkEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportWalkEnable(), this.i.getSportWalkRecordType());
            w(eVar.j, i, this.i.getSportWalkEnable(), this.i.getSportWalkRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_walk);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.i == null) {
            return 0;
        }
        return this.k.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i < this.k.size()) {
            return this.k.get(i).a;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        viewHolder.itemView.getContext();
        int itemViewType = getItemViewType(i);
        switch (itemViewType) {
            case 0:
                x((e) viewHolder, itemViewType);
                break;
            case 1:
                C((e) viewHolder, itemViewType);
                break;
            case 2:
                E((e) viewHolder, itemViewType);
                break;
            case 3:
                B((e) viewHolder, itemViewType);
                break;
            case 4:
                z((e) viewHolder, itemViewType);
                break;
            case 5:
                A((e) viewHolder, itemViewType);
                break;
            case 6:
                D((e) viewHolder, itemViewType);
                break;
            case 7:
                y((e) viewHolder, itemViewType);
                break;
            case 8:
                ((f) viewHolder).G(this.k.get(i).b);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i != 8 ? i != 9 ? new e(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_sport_health_settings_item_switch, viewGroup, false)) : new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_divider, viewGroup, false)) : new f(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_item_sport_health_setting_category_title, viewGroup, false));
    }

    public void setOnItemClickListener(d dVar) {
    }

    public final /* synthetic */ void u(int i, boolean z, int i2, View view) {
    }

    public void v(COUISwitch cOUISwitch, int i, boolean z, int i2) {
        cOUISwitch.setOnLoadingStateChangedListener(new b(cOUISwitch, i, z, i2));
    }

    @SuppressLint({"SetTextI18n"})
    public final void w(TextView textView, final int i, final boolean z, final int i2) {
        String string = jf8.a().getString(R$string.settings_health_auto_recognize_sport_record_type_one);
        String string2 = jf8.a().getString(R$string.settings_health_auto_recognize_sport_record_type_two);
        if (i2 != 1) {
            string = string2;
        }
        if (!apk.a(this.j).X1()) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(string);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mw0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.u(i, z, i2, view);
            }
        });
    }

    public final void x(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getAutoRecognizeSportEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, !this.i.getAutoRecognizeSportEnable(), 1);
        } else {
            eVar.k.setClickable(false);
        }
        if (apk.a(this.j).O2()) {
            eVar.i.setText(R$string.settings_health_auto_recognize_sport_new);
            eVar.j.setText(R$string.settings_health_auto_recognize_sport_des_new);
        } else {
            eVar.i.setText(R$string.settings_health_auto_recognize_sport);
            eVar.j.setText(R$string.settings_health_auto_recognize_sport_des_watch3);
        }
    }

    public final void y(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportClimbeEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportClimbeEnable(), this.i.getSportClimbeRecordType());
            w(eVar.j, i, this.i.getSportClimbeEnable(), this.i.getSportClimbeRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_climbe);
    }

    public final void z(e eVar, int i) {
        eVar.G();
        jyk jykVar = this.i;
        if (jykVar != null) {
            eVar.k.setChecked(jykVar.getSportEllipticalEnable());
            eVar.k.setClickable(true);
            v(eVar.k, i, true ^ this.i.getSportEllipticalEnable(), this.i.getSportEllipticalRecordType());
            w(eVar.j, i, this.i.getSportEllipticalEnable(), this.i.getSportEllipticalRecordType());
        } else {
            eVar.k.setClickable(false);
        }
        eVar.i.setText(R$string.settings_health_auto_recognize_sport_elliptical);
    }
}
