package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.os.Handler;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
public class zzfil extends zzfgz {
    public static final int zza = 1;
    private Context zzb;
    private zzfim zzc;
    private Handler zzd;

    public zzfil(Context context, int i, zzfhd zzfhdVar) {
        super(context, i, zzfhdVar);
        this.zzb = context;
        this.zzd = zzfhdVar.zzc();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void activateService(zzfdc zzfdcVar) {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void cancel() {
        zzfim zzfimVar = this.zzc;
        if (zzfimVar != null) {
            zzfimVar.zzf();
            this.zzc = null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void changeSubscription(zzfdg zzfdgVar) {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkDownloadInfo(zzfdi zzfdiVar) {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkEligibleOnly(zzfdk zzfdkVar) {
        zzfim zzfimVar = this.zzc;
        if (zzfimVar != null) {
            zzfimVar.zzf();
        }
        this.mUIMediatorRequest = 13;
        String strZzt = zzfhd.zza().zzt();
        zzfhz zzfhzVarZza = zzfhz.zza(zzfhw.zzb(strZzt));
        if (zzfhzVarZza == null) {
            OdsaLog.e("Unsupported carrier mccMnc: ".concat(String.valueOf(strZzt)));
            sendResponse(zzfeo.FAIL, 5000);
        } else {
            OdsaLog.d("Executing checkEligibleOnly...");
            zzfib zzfibVar = new zzfib(this.zzb, this.mSlotIndex, this.zzd.getLooper(), this.zzd, zzfhzVarZza);
            this.zzc = zzfibVar;
            zzfibVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void checkOneNumber(zzfdm zzfdmVar) {
        zzfim zzfimVar = this.zzc;
        if (zzfimVar != null) {
            zzfimVar.zzf();
        }
        this.mUIMediatorRequest = 9;
        String strZzt = zzfhd.zza().zzt();
        zzfhz zzfhzVarZza = zzfhz.zza(zzfhw.zzb(strZzt));
        if (zzfhzVarZza == null) {
            OdsaLog.e("Unsupported carrier mccMnc: ".concat(String.valueOf(strZzt)));
            sendResponse(zzfeo.FAIL, 5000);
        } else {
            OdsaLog.d("Executing checkServiceStatus...");
            zzfid zzfidVar = new zzfid(this.zzb, this.mSlotIndex, this.zzd.getLooper(), this.zzd, zzfhzVarZza);
            this.zzc = zzfidVar;
            zzfidVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void registerPushToken(zzfdt zzfdtVar) {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfgz
    public void startSubscription(zzfdv zzfdvVar) {
        zzfim zzfimVar = this.zzc;
        if (zzfimVar != null) {
            zzfimVar.zzf();
        }
        this.mUIMediatorRequest = 3;
        String strZzt = zzfhd.zza().zzt();
        OdsaLog.e("Carrier mccMnc: ".concat(String.valueOf(strZzt)));
        zzfhz zzfhzVarZza = zzfhz.zza(zzfhw.zzb(strZzt));
        if (zzfhzVarZza == null) {
            OdsaLog.e("Unsupported carrier mccMnc: ".concat(String.valueOf(strZzt)));
            sendResponse(zzfeo.FAIL, 5000);
        } else {
            zzfiq zzfiqVar = new zzfiq(this.zzb, this.mSlotIndex, this.zzd.getLooper(), this.zzd, zzfhzVarZza);
            this.zzc = zzfiqVar;
            zzfiqVar.zze();
        }
    }
}
