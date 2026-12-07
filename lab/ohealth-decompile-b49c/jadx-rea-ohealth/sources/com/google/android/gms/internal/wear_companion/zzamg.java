package com.google.android.gms.internal.wear_companion;

import com.oplus.pantaconnect.sdk.connectionservice.lan.LanConstants;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzamg {
    public static final int zza = 1;
    public static final int zzb = 2;
    public static final int zzc = 3;
    public static final int zzd = 4;
    public static final int zze = 5;
    public static final int zzf = 6;
    public static final int zzg = 7;
    public static final int zzh = 8;
    private static final /* synthetic */ int[] zzi = {zza, zzb, zzc, zzd, zze, zzf, zzg, zzh};

    public static int[] values$ar$edu$1e72a69c_0() {
        return new int[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh};
    }

    public static /* synthetic */ String zza(int i) {
        switch (i) {
            case 1:
                return LanConstants.STATE_IDLE;
            case 2:
                return "IN_PROGRESS";
            case 3:
                return "WAITING_INSTALL";
            case 4:
                return "WAITING_REBOOT";
            case 5:
                return "REBOOT_IN_PROGRESS";
            case 6:
                return "OTA_FAILED";
            case 7:
                return "NON_DAY_ZERO_OTA";
            case 8:
                return "STATUS_NOT_SET";
            default:
                return AbstractJsonLexerKt.NULL;
        }
    }
}
