package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfdv extends zzfdy {
    private zzfef zzb;

    public zzfdv(zzfeb zzfebVar, zzfef zzfefVar) {
        super(zzfebVar);
        this.zzb = zzfefVar;
    }

    public boolean zza() {
        if (this.zzb != null) {
            return true;
        }
        OdsaLog.d("companionServiceType is null");
        return false;
    }

    public zzfef zzb() {
        return this.zzb;
    }

    public void zzc(zzfef zzfefVar) {
        this.zzb = zzfefVar;
    }
}
