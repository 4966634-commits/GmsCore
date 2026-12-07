package com.oplus.aiunit.vision;

import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzhn;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class pyr implements Callable<byte[]> {
    public final /* synthetic */ zzbf i;
    public final /* synthetic */ String j;
    public final /* synthetic */ zzhn k;

    public pyr(zzhn zzhnVar, zzbf zzbfVar, String str) {
        this.i = zzbfVar;
        this.j = str;
        this.k = zzhnVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() throws Exception {
        this.k.zza.p0();
        return this.k.zza.k0().t(this.i, this.j);
    }
}
