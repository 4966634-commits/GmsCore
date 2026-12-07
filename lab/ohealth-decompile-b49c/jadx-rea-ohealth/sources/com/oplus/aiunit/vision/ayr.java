package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class ayr implements Runnable {
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn i;
    public final /* synthetic */ zzhn j;

    public ayr(zzhn zzhnVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznVar;
        this.j = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.j.zza.p0();
        this.j.zza.Z(this.i);
    }
}
