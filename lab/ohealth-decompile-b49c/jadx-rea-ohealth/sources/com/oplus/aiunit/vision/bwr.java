package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzac;
import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class bwr implements Runnable {
    public final /* synthetic */ zzac i;
    public final /* synthetic */ zzhn j;

    public bwr(zzhn zzhnVar, zzac zzacVar) {
        this.i = zzacVar;
        this.j = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.j.zza.p0();
        if (this.i.zzc.zza() == null) {
            this.j.zza.o(this.i);
        } else {
            this.j.zza.Q(this.i);
        }
    }
}
