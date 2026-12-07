package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzhn;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class tyr implements Runnable {
    public final /* synthetic */ zzbf i;
    public final /* synthetic */ String j;
    public final /* synthetic */ zzhn k;

    public tyr(zzhn zzhnVar, zzbf zzbfVar, String str) {
        this.i = zzbfVar;
        this.j = str;
        this.k = zzhnVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        this.k.zza.p0();
        this.k.zza.r(this.i, this.j);
    }
}
