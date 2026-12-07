package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfdg extends zzfdy {
    private zzfec zzb;
    private String zzc;
    private zzfef zzd;

    public zzfdg(zzfeb zzfebVar, zzfec zzfecVar, String str, zzfef zzfefVar) {
        super(zzfebVar);
        this.zzb = zzfecVar;
        this.zzc = str;
        this.zzd = zzfefVar;
    }

    public boolean zza() {
        if (this.zzb == null) {
            OdsaLog.d("ChangeSubscriptionType is null");
            return false;
        }
        if (!TextUtils.isEmpty(this.zzc)) {
            return true;
        }
        OdsaLog.d("companionIccid is null");
        return false;
    }

    public zzfec zzb() {
        return this.zzb;
    }

    public String zzc() {
        return this.zzc;
    }

    public zzfef zzd() {
        return this.zzd;
    }

    public void zze(zzfec zzfecVar) {
        this.zzb = zzfecVar;
    }

    public void zzf(String str) {
        this.zzc = str;
    }

    public void zzg(zzfef zzfefVar) {
        this.zzd = zzfefVar;
    }
}
