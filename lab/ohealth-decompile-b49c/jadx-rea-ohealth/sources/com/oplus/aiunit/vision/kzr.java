package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class kzr implements Callable<List<cns>> {
    public final /* synthetic */ String i;
    public final /* synthetic */ zzhn j;

    public kzr(zzhn zzhnVar, String str) {
        this.i = str;
        this.j = zzhnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<cns> call() throws Exception {
        this.j.zza.p0();
        return this.j.zza.c0().N0(this.i);
    }
}
