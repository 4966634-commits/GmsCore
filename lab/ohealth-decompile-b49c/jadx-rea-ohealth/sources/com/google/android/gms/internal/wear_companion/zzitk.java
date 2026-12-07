package com.google.android.gms.internal.wear_companion;

import com.alibaba.fastjson.asm.Opcodes;

/* loaded from: classes3.dex */
public final class zzitk extends zzito {
    private static final zzito zza = new zzitk();

    private zzitk() {
    }

    public static zzito zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzito
    public final int zzb(zzitl zzitlVar, int i, String str, int i2, int i3, int i4) throws zzitn {
        zzitg zzitgVarZza;
        char cCharAt = str.charAt(i4);
        zziqu zziquVarZzb = zziqu.zzb(str, i3, i4, (cCharAt & ' ') == 0);
        zziqt zziqtVarZza = zziqt.zza(cCharAt);
        int i5 = i4 + 1;
        if (zziqtVarZza != null) {
            if (!zziquVarZzb.zzi(zziqtVarZza)) {
                throw zzitn.zza("invalid format specifier", str, i2, i5);
            }
            zzitgVarZza = zziti.zza(i, zziqtVarZza, zziquVarZzb);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!zziquVarZzb.zzh(Opcodes.IF_ICMPNE, false)) {
                throw zzitn.zza("invalid format specification", str, i2, i5);
            }
            int i6 = i4 + 2;
            if (i6 > str.length()) {
                throw zzitn.zzb("truncated format specifier", str, i2);
            }
            zzite zziteVarZza = zzite.zza(str.charAt(i5));
            if (zziteVarZza == null) {
                throw zzitn.zzb("illegal date/time conversion", str, i5);
            }
            zzitgVarZza = zzitf.zza(zziteVarZza, zziquVarZzb, i);
            i5 = i6;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw zzitn.zza("invalid format specification", str, i2, i5);
            }
            if (!zziquVarZzb.zzh(Opcodes.IF_ICMPNE, false)) {
                throw zzitn.zza("invalid format specification", str, i2, i5);
            }
            zzitgVarZza = new zzitj(zziquVarZzb, i, zziquVarZzb);
        }
        zzitlVar.zzk(i2, i5, zzitgVarZza);
        return i5;
    }
}
