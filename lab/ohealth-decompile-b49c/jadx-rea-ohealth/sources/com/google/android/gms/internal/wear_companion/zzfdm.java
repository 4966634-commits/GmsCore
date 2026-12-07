package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfdm extends zzfdy {
    private zzfee zzb;

    public zzfdm(zzfeb zzfebVar, zzfee zzfeeVar) {
        super(zzfebVar);
        this.zzb = zzfeeVar;
    }

    public boolean zza() {
        if (this.zzb != null) {
            return true;
        }
        OdsaLog.d("companionDeviceInfo is null");
        return false;
    }

    public zzfee zzb() {
        return this.zzb;
    }

    public void zzc(zzfee zzfeeVar) {
        this.zzb = zzfeeVar;
    }
}
