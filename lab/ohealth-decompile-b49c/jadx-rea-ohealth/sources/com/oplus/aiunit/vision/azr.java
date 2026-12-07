package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzhn;
import com.google.android.gms.measurement.internal.zzno;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class azr implements Runnable {
    public final /* synthetic */ zzno i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ zzhn k;

    public azr(zzhn zzhnVar, zzno zznoVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zznoVar;
        this.j = zznVar;
        this.k = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.k.zza.p0();
        if (this.i.zza() == null) {
            this.k.zza.B(this.i.zza, this.j);
        } else {
            this.k.zza.t(this.i, this.j);
        }
    }
}
