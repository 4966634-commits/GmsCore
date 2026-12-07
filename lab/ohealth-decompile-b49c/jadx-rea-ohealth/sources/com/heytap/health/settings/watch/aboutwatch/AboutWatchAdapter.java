package com.heytap.health.settings.watch.aboutwatch;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o5;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ur5;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class AboutWatchAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public e i;
    public o5 j;
    public boolean k = false;
    public String l;
    public List<b> m;

    public class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
        public String toString() {
            return super.toString();
        }
    }

    public static class b {
        public final int a;

        public b(int i) {
            this.a = i;
        }
    }

    public static class c extends RecyclerView.ViewHolder {
        public TextView i;
        public View j;
        public ImageView k;
        public ImageView l;

        public c(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = view.findViewById(R$id.red_dot);
            this.k = (ImageView) view.findViewById(R$id.iv_warn);
            this.l = (ImageView) view.findViewById(R$id.color_preference_widget_jump);
            view.findViewById(R$id.tv_detail).setVisibility(8);
        }
    }

    public static class d extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;

        public d(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_description);
        }
    }

    public interface e {
        void d9(int i);

        void h5(int i);

        void x4(int i);
    }

    public AboutWatchAdapter(String str, List<b> list) {
        ArrayList arrayList = new ArrayList();
        this.m = arrayList;
        this.l = str;
        arrayList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(int i, View view) {
        e eVar = this.i;
        if (eVar != null) {
            eVar.d9(i);
        }
    }

    public final /* synthetic */ void A(int i, View view) {
        e eVar = this.i;
        if (eVar != null) {
            eVar.h5(i);
        }
    }

    public void B(o5 o5Var) {
        this.j = o5Var;
        this.k = ((Boolean) ur5.e(o5Var.f()).a(new Function1() { // from class: com.oplus.aiunit.vision.n5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).S7());
            }
        })).booleanValue();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.m.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.m.get(i).a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        String strA = "_ _._ _._ _";
        String strH = "_ _ ._ _ ._ _";
        String strD = "_ _";
        switch (getItemViewType(i)) {
            case 0:
                d dVar = (d) viewHolder;
                dVar.i.setText(R$string.settings_about_watch_device_name);
                o5 o5Var = this.j;
                if (o5Var != null && !TextUtils.isEmpty(o5Var.d())) {
                    strD = this.j.d();
                }
                dVar.j.setText(strD);
                break;
            case 2:
                d dVar2 = (d) viewHolder;
                dVar2.i.setText(R$string.settings_about_watch_type);
                o5 o5Var2 = this.j;
                if (o5Var2 != null && !TextUtils.isEmpty(o5Var2.f())) {
                    strD = this.j.f();
                }
                dVar2.j.setText(strD);
                break;
            case 3:
                d dVar3 = (d) viewHolder;
                dVar3.i.setText(R$string.settings_about_watch_os_version);
                o5 o5Var3 = this.j;
                if (o5Var3 != null && !TextUtils.isEmpty(o5Var3.h())) {
                    strH = this.j.h();
                }
                dVar3.j.setText(strH);
                break;
            case 4:
                d dVar4 = (d) viewHolder;
                dVar4.i.setText(R$string.settings_about_watch_sys_version);
                o5 o5Var4 = this.j;
                if (o5Var4 != null && !TextUtils.isEmpty(o5Var4.l())) {
                    strH = this.j.l();
                }
                dVar4.j.setText(strH);
                break;
            case 5:
                d dVar5 = (d) viewHolder;
                dVar5.i.setText(R$string.settings_about_watch_internal);
                o5 o5Var5 = this.j;
                if (o5Var5 != null && !TextUtils.isEmpty(o5Var5.e())) {
                    strH = this.j.e();
                }
                dVar5.j.setText(strH);
                break;
            case 6:
                d dVar6 = (d) viewHolder;
                dVar6.i.setText(R$string.settings_about_watch_android);
                o5 o5Var6 = this.j;
                if (o5Var6 != null && !TextUtils.isEmpty(o5Var6.a())) {
                    strA = this.j.a();
                }
                dVar6.j.setText(strA);
                break;
            case 7:
                d dVar7 = (d) viewHolder;
                dVar7.i.setText(R$string.settings_about_watch_base_band);
                o5 o5Var7 = this.j;
                if (o5Var7 != null && !TextUtils.isEmpty(o5Var7.b())) {
                    strA = this.j.b();
                }
                Context context = dVar7.j.getContext();
                if (w(strA, dVar7.j.getPaint(), oth.e(context) - oth.a(context, 48.0f)) > 1) {
                    dVar7.itemView.getLayoutParams().height = oth.a(dVar7.j.getContext(), 81.0f);
                }
                dVar7.j.setText(strA);
                break;
            case 8:
                d dVar8 = (d) viewHolder;
                dVar8.i.setText(R$string.settings_about_watch_storage);
                o5 o5Var8 = this.j;
                if (o5Var8 != null && !TextUtils.isEmpty(o5Var8.j())) {
                    strD = v(dVar8.j.getContext(), this.j.j());
                }
                dVar8.j.setText(strD);
                break;
            case 9:
                d dVar9 = (d) viewHolder;
                dVar9.i.setText(R$string.settings_about_watch_operator);
                o5 o5Var9 = this.j;
                if (o5Var9 != null && !TextUtils.isEmpty(o5Var9.g())) {
                    strD = this.j.g();
                }
                dVar9.j.setText(strD);
                break;
            case 10:
                d dVar10 = (d) viewHolder;
                if (this.k) {
                    dVar10.i.setText(R$string.settings_about_watch_imei);
                } else {
                    dVar10.i.setText(R$string.settings_about_watch_device_code);
                }
                o5 o5Var10 = this.j;
                if (o5Var10 != null && !TextUtils.isEmpty(o5Var10.i())) {
                    strD = this.j.i();
                }
                dVar10.j.setText(strD);
                break;
            case 11:
                d dVar11 = (d) viewHolder;
                dVar11.i.setText(R$string.settings_about_watch_serial);
                o5 o5Var11 = this.j;
                if (o5Var11 != null && !TextUtils.isEmpty(o5Var11.k())) {
                    strD = this.j.k();
                }
                dVar11.j.setText(strD);
                break;
            case 12:
                d dVar12 = (d) viewHolder;
                dVar12.i.setText(R$string.settings_about_watch_bt);
                o5 o5Var12 = this.j;
                dVar12.j.setText((o5Var12 == null || TextUtils.isEmpty(o5Var12.c())) ? "_ _:_ _:_ _:_ _:_ _:_ _" : this.j.c());
                break;
            case 14:
                c cVar = (c) viewHolder;
                cVar.k.setVisibility(8);
                cVar.i.setText(R$string.settings_about_watch_law);
                cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.y(i, view);
                    }
                });
                break;
            case 16:
                d dVar13 = (d) viewHolder;
                dVar13.i.setText(com.heytap.health.band.R$string.band_about_sn);
                o5 o5Var13 = this.j;
                dVar13.j.setText((o5Var13 == null || TextUtils.isEmpty(o5Var13.k())) ? "_ _ " : this.j.k());
                break;
            case 17:
                c cVar2 = (c) viewHolder;
                cVar2.k.setVisibility(8);
                cVar2.i.setText(R$string.settings_psi);
                cVar2.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.z(i, view);
                    }
                });
                break;
            case 18:
                c cVar3 = (c) viewHolder;
                cVar3.k.setVisibility(8);
                cVar3.i.setText(R$string.settings_user_manual);
                cVar3.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.i.A(i, view);
                    }
                });
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return (i == 1 || i == 13) ? new a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_divider, viewGroup, false)) : (i == 14 || i == 17 || i == 18) ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_common, viewGroup, false)) : new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.settings_watch_more_settings_item_description, viewGroup, false));
    }

    public void setOnLawItemClickListener(e eVar) {
        this.i = eVar;
    }

    public final String v(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "_ _";
        }
        try {
            String[] strArrSplit = str.split("-");
            return strArrSplit.length >= 2 ? context.getResources().getString(R$string.settings_storage_used_total_size, strArrSplit[1], strArrSplit[0]) : str;
        } catch (Exception unused) {
            f2b.g("AboutWatchAdapter", "covert error");
            return str;
        }
    }

    public final int w(String str, Paint paint, int i) {
        if (paint == null || TextUtils.isEmpty(str) || i == 0) {
            return 0;
        }
        int iCeil = (int) Math.ceil(paint.measureText(str));
        return (iCeil / i) + (iCeil % i != 0 ? 1 : 0);
    }

    public int x(String str) {
        o5 o5Var = this.j;
        if (o5Var != null && !TextUtils.isEmpty(o5Var.l())) {
            str = this.j.l();
        }
        return (str == null || str.indexOf("EU") == -1) ? 0 : 1;
    }

    public final /* synthetic */ void z(int i, View view) {
        e eVar = this.i;
        if (eVar != null) {
            eVar.x4(i);
        }
    }
}
