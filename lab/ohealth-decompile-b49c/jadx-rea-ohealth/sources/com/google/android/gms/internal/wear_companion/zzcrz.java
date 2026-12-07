package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzcrz {
    private static final String[] zza = zzbni.zza(zzctd.zza(), "[CdmScanFilter]");

    public static final CdmAssociationManager.WatchPairingStatus zza(byte b) {
        String[] strArr = zza;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf((int) b).length() + 17);
            sb.append("watchPairingData=");
            sb.append((int) b);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        int i = b & 3;
        return i == 2 ? new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzh(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzg.zza) : i == 3 ? new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzh(com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzg.zzb) : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzf.zza;
    }

    public static final CdmAssociationManager.WatchPairingStatus zzb(byte[] bArr) {
        return (bArr == null || bArr[0] < 7) ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzf.zza : zza(bArr[7]);
    }

    public static final com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzc(byte b) {
        String[] strArr = zza;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf((int) b).length() + 28);
            sb.append("phoneSwitchingRequestSource=");
            sb.append((int) b);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        int i = b & 3;
        return i == 1 ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zzb : i == 2 ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zzc : i == 3 ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zzd : com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zza;
    }

    public static final DeviceExperience zzd(byte b) {
        String[] strArr = zza;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf((int) b).length() + 26);
            sb.append("deviceSetupExperienceData=");
            sb.append((int) b);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        int i = b & 8;
        return i == 8 ? DeviceExperience.MATERIAL3 : i == 0 ? DeviceExperience.DEFAULT : DeviceExperience.DEFAULT;
    }

    public static final DeviceExperience zze(byte[] bArr) {
        return (bArr == null || bArr[0] < 7) ? DeviceExperience.DEFAULT : zzd(bArr[7]);
    }
}
