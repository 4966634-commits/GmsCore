package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class owr implements Callable<List<cns>> {
    public final /* synthetic */ String i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;
    public final /* synthetic */ zzhn l;

    public owr(zzhn zzhnVar, String str, String str2, String str3) {
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = zzhnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<cns> call() throws Exception {
        this.l.zza.p0();
        return this.l.zza.c0().u0(this.i, this.j, this.k);
    }
}
