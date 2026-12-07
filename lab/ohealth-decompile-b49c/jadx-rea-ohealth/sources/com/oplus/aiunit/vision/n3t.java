package com.oplus.aiunit.vision;

import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class n3t {
    public com.google.android.gms.internal.measurement.y0 a;
    public Long b;
    public long c;
    public final /* synthetic */ vws d;

    public final com.google.android.gms.internal.measurement.y0 a(String str, com.google.android.gms.internal.measurement.y0 y0Var) {
        Object obj;
        String strA0 = y0Var.a0();
        List<com.google.android.gms.internal.measurement.a1> listB0 = y0Var.b0();
        this.d.j();
        Long l = (Long) com.google.android.gms.measurement.internal.o.a0(y0Var, "_eid");
        boolean z = l != null;
        if (z && strA0.equals("_ep")) {
            ise.l(l);
            this.d.j();
            strA0 = (String) com.google.android.gms.measurement.internal.o.a0(y0Var, "_en");
            if (TextUtils.isEmpty(strA0)) {
                this.d.zzj().D().b("Extra parameter without an event name. eventId", l);
                return null;
            }
            if (this.a == null || this.b == null || l.longValue() != this.b.longValue()) {
                Pair<com.google.android.gms.internal.measurement.y0, Long> pairC = this.d.l().C(str, l);
                if (pairC == null || (obj = pairC.first) == null) {
                    this.d.zzj().D().c("Extra parameter without existing main event. eventName, eventId", strA0, l);
                    return null;
                }
                this.a = (com.google.android.gms.internal.measurement.y0) obj;
                this.c = ((Long) pairC.second).longValue();
                this.d.j();
                this.b = (Long) com.google.android.gms.measurement.internal.o.a0(this.a, "_eid");
            }
            long j = this.c - 1;
            this.c = j;
            if (j <= 0) {
                rnq rnqVarL = this.d.l();
                rnqVarL.i();
                rnqVarL.zzj().F().b("Clearing complex main event info. appId", str);
                try {
                    rnqVarL.w().execSQL("delete from main_event_params where app_id=?", new String[]{str});
                } catch (SQLiteException e) {
                    rnqVarL.zzj().B().b("Error clearing complex main event", e);
                }
            } else {
                this.d.l().f0(str, l, this.c, this.a);
            }
            ArrayList arrayList = new ArrayList();
            for (com.google.android.gms.internal.measurement.a1 a1Var : this.a.b0()) {
                this.d.j();
                if (com.google.android.gms.measurement.internal.o.A(y0Var, a1Var.b0()) == null) {
                    arrayList.add(a1Var);
                }
            }
            if (arrayList.isEmpty()) {
                this.d.zzj().D().b("No unique parameters in main event. eventName", strA0);
            } else {
                arrayList.addAll(listB0);
                listB0 = arrayList;
            }
        } else if (z) {
            this.b = l;
            this.a = y0Var;
            this.d.j();
            Object objA0 = com.google.android.gms.measurement.internal.o.a0(y0Var, "_epc");
            long jLongValue = ((Long) (objA0 != null ? objA0 : 0L)).longValue();
            this.c = jLongValue;
            if (jLongValue <= 0) {
                this.d.zzj().D().b("Complex event with zero extra param count. eventName", strA0);
            } else {
                this.d.l().f0(str, (Long) ise.l(l), this.c, y0Var);
            }
        }
        return (com.google.android.gms.internal.measurement.y0) ((com.google.android.gms.internal.measurement.u1) y0Var.w().y(strA0).E().x(listB0).zzag());
    }

    public n3t(vws vwsVar) {
        this.d = vwsVar;
    }
}
