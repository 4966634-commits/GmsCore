package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;

/* loaded from: classes3.dex */
public final class rvr implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ long l;
    public final /* synthetic */ zzhn m;

    public rvr(zzhn zzhnVar, String str, String str2, String str3, long j) {
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = j;
        this.m = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.i;
        if (str == null) {
            this.m.zza.C(this.j, null);
        } else {
            this.m.zza.C(this.j, new was(this.k, str, this.l));
        }
    }
}
