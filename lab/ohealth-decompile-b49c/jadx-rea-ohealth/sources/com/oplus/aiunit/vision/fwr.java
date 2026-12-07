package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class fwr implements Runnable {
    public final /* synthetic */ zzac i;
    public final /* synthetic */ com.google.android.gms.measurement.internal.zzn j;
    public final /* synthetic */ zzhn k;

    public fwr(zzhn zzhnVar, zzac zzacVar, com.google.android.gms.measurement.internal.zzn zznVar) {
        this.i = zzacVar;
        this.j = zznVar;
        this.k = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.k.zza.p0();
        if (this.i.zzc.zza() == null) {
            this.k.zza.p(this.i, this.j);
        } else {
            this.k.zza.R(this.i, this.j);
        }
    }
}
