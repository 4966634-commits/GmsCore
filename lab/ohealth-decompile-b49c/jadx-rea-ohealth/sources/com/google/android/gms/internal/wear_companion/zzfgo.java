package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfgo {
    private Context zza;
    private zzfgp zzb;
    private zzfgn zzc;

    public zzfgo(Context context, Handler handler) {
        this.zza = context;
        this.zzb = new zzfgp(handler);
        this.zzc = new zzfgn(context);
    }

    public String zza() {
        return this.zzc.zza();
    }

    public void zzb() {
        OdsaLog.d("SharedToken receiver registered");
        Context context = this.zza;
        zzfgp zzfgpVar = this.zzb;
        context.registerReceiver(zzfgpVar, zzfgpVar.zza());
    }

    public void zzc() {
        OdsaLog.d("SharedToken receiver unregistered");
        this.zza.unregisterReceiver(this.zzb);
    }
}
