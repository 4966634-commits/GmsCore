package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzal;
import com.google.android.gms.measurement.internal.zzhn;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class kyr implements Callable<zzal> {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzhn j;

    public kyr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = zzhnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzal call() throws Exception {
        this.j.zza.p0();
        return new zzal(this.j.zza.c(this.i.zza));
    }
}
