package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;

/* loaded from: classes3.dex */
public class zzfgu {
    private Context zza;
    private zzfgt zzb;

    public zzfgu(Context context, Handler handler) {
        this.zza = context;
        this.zzb = new zzfgt(handler);
    }

    public void zza() {
        Context context = this.zza;
        zzfgt zzfgtVar = this.zzb;
        context.registerReceiver(zzfgtVar, zzfgtVar.zza());
    }

    public void zzb() {
        this.zza.unregisterReceiver(this.zzb);
    }
}
