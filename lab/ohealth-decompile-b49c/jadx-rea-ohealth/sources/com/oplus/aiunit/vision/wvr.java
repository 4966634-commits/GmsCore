package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class wvr implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzhn j;

    public wvr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.j.zza.p0();
        this.j.zza.X(this.i);
    }
}
