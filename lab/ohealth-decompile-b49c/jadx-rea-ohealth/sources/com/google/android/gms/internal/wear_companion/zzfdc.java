package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfdc extends zzfdy {
    private zzfeh zzb;
    private zzfef zzc;
    private String zzd;

    public zzfdc(zzfeb zzfebVar, zzfeh zzfehVar, zzfef zzfefVar, String str) {
        super(zzfebVar);
        this.zzb = zzfehVar;
        this.zzc = zzfefVar;
        this.zzd = str;
    }

    public boolean zza() {
        if (this.zzb == null) {
            OdsaLog.d("downloadType is null");
            return false;
        }
        if (this.zzc == null) {
            OdsaLog.d("companionServiceType is null");
            return false;
        }
        if (!TextUtils.isEmpty(this.zzd)) {
            return true;
        }
        OdsaLog.d("companionIccid is null");
        return false;
    }

    public zzfeh zzb() {
        return this.zzb;
    }

    public zzfef zzc() {
        return this.zzc;
    }

    public String zzd() {
        return this.zzd;
    }

    public void zze(zzfeh zzfehVar) {
        this.zzb = zzfehVar;
    }

    public void zzf(zzfef zzfefVar) {
        this.zzc = zzfefVar;
    }

    public void zzg(String str) {
        this.zzd = str;
    }
}
