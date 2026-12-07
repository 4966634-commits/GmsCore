package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class fyr implements Runnable {
    public final /* synthetic */ zzbf i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ zzhn k;

    public fyr(zzhn zzhnVar, zzbf zzbfVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zzbfVar;
        this.j = zznVar;
        this.k = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.k.zzc(this.k.zzb(this.i, this.j), this.j);
    }
}
