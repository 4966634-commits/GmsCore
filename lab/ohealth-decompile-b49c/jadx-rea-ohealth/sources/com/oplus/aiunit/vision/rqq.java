package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.zzba;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class rqq {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final long e;
    public final zzba f;

    public rqq(bur burVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        zzba zzbaVar;
        ise.f(str2);
        ise.f(str3);
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            burVar.zzj().G().b("Event created with reverse previous/current timestamps. appId", nkr.q(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbaVar = new zzba(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    burVar.zzj().B().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objN0 = burVar.G().n0(next, bundle2.get(next));
                    if (objN0 == null) {
                        burVar.zzj().G().b("Param value can't be null", burVar.y().f(next));
                        it.remove();
                    } else {
                        burVar.G().J(bundle2, next, objN0);
                    }
                }
            }
            zzbaVar = new zzba(bundle2);
        }
        this.f = zzbaVar;
    }

    public final rqq a(bur burVar, long j) {
        return new rqq(burVar, this.c, this.a, this.b, this.d, j, this.f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.b + "', params=" + String.valueOf(this.f) + "}";
    }

    public rqq(bur burVar, String str, String str2, String str3, long j, long j2, zzba zzbaVar) {
        ise.f(str2);
        ise.f(str3);
        ise.l(zzbaVar);
        this.a = str2;
        this.b = str3;
        this.c = TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            burVar.zzj().G().c("Event created with reverse previous/current timestamps. appId, name", nkr.q(str2), nkr.q(str3));
        }
        this.f = zzbaVar;
    }
}
