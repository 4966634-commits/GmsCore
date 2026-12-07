package com.google.android.gms.internal.wear_companion;

import android.text.TextUtils;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfdq {
    private zzfeq zza;
    private zzfep zzb;
    private zzfed zzc;
    private zzfee zzd;

    public zzfdq(zzfeq zzfeqVar, zzfep zzfepVar, zzfed zzfedVar, zzfee zzfeeVar) {
        this.zza = zzfeqVar;
        this.zzb = zzfepVar;
        this.zzc = zzfedVar;
        this.zzd = zzfeeVar;
    }

    public boolean zza() {
        zzfeq zzfeqVar = this.zza;
        if (zzfeqVar == null || this.zzb == null || this.zzc == null || this.zzd == null) {
            OdsaLog.d("mandatory parameter is null");
            return false;
        }
        if (zzfeqVar.zzb() >= 0) {
            if (!TextUtils.isEmpty(zzfeqVar.zza())) {
                return true;
            }
            OdsaLog.d("incorrect primaryMccMnc");
            return false;
        }
        OdsaLog.d("incorrect slotId : " + this.zza.zzb());
        return false;
    }

    public void zzb(zzfeq zzfeqVar) {
        this.zza = zzfeqVar;
    }

    public void zzc(zzfep zzfepVar) {
        this.zzb = zzfepVar;
    }

    public void zzd(zzfed zzfedVar) {
        this.zzc = zzfedVar;
    }

    public void zze(zzfee zzfeeVar) {
        this.zzd = zzfeeVar;
    }

    public zzfeq zzf() {
        return this.zza;
    }

    public zzfep zzg() {
        return this.zzb;
    }

    public zzfed zzh() {
        return this.zzc;
    }

    public zzfee zzi() {
        return this.zzd;
    }
}
