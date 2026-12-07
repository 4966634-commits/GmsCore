package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import com.google.android.libraries.wear.companion.odsa.flow.mnoe.api.carrier.VerizonEpsComponent;

/* loaded from: classes3.dex */
public class zzfhz {
    private static zzfhz zzf = new zzfhz(zzfhw.MOCK, 10000, 0, zzfhy.ICCID, new zzfie("com.samsung.mockmvs", "com.samsung.mockmvs.MockMvsService"));
    private static zzfhz zzg = new zzfhz(zzfhw.VERIZON, 60000, 2, zzfhy.IMSI, new VerizonEpsComponent("com.verizon.mips.services", "com.verizon.eps.EuiccProvisioningService", "android.permission.READ_PHONE_STATE"), new VerizonEpsComponent("com.verizon.loginengine.unbranded", "com.verizon.eps.EuiccProvisioningService", "android.permission.READ_PHONE_STATE"));
    private zzfhw zza;
    private zzfie[] zzb;
    private int zzc;
    private int zzd;
    private zzfhy zze;

    private zzfhz(zzfhw zzfhwVar, int i, int i2, zzfhy zzfhyVar, zzfie... zzfieVarArr) {
        this.zza = zzfhwVar;
        this.zzc = i;
        this.zzd = i2;
        this.zze = zzfhyVar;
        this.zzb = zzfieVarArr;
    }

    public static zzfhz zza(zzfhw zzfhwVar) {
        if (zzfhwVar == null) {
            return null;
        }
        int i = zzfhx.zza[zzfhwVar.ordinal()];
        if (i == 1) {
            return zzg;
        }
        if (i == 2 && !Build.TYPE.equals("user")) {
            return zzf;
        }
        return null;
    }

    public zzfhw zzb() {
        return this.zza;
    }

    public zzfie[] zzc() {
        return this.zzb;
    }

    public int zzd() {
        return this.zzc;
    }

    public int zze() {
        return this.zzd;
    }

    public zzfhy zzf() {
        return this.zze;
    }
}
