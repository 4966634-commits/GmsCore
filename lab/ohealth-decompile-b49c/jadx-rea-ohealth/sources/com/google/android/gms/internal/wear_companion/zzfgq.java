package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes3.dex */
public class zzfgq implements zzfgr {
    private final zzfgo zza;

    public zzfgq(Context context, Handler handler) {
        this.zza = new zzfgo(context, handler);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgr
    public String zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgr
    public void zzb() {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgr
    public void zzc() {
        this.zza.zzc();
    }
}
