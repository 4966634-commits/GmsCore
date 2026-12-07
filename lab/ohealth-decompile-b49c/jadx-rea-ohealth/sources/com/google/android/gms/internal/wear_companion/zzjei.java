package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class zzjei extends zzjbm {
    private static final zzjbn zza = zzd(zzjbj.LAZILY_PARSED_NUMBER);
    private final zzjbk zzb;

    private zzjei(zzjbk zzjbkVar) {
        this.zzb = zzjbkVar;
    }

    public static zzjbn zzc(zzjbk zzjbkVar) {
        return zzjbkVar == zzjbj.LAZILY_PARSED_NUMBER ? zza : zzd(zzjbkVar);
    }

    private static zzjbn zzd(zzjbk zzjbkVar) {
        return new zzjeg(new zzjei(zzjbkVar));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ Object zza(zzjgw zzjgwVar) throws IOException {
        int iZzu = zzjgwVar.zzu();
        int[] iArr = zzjeh.zza;
        int i = iZzu - 1;
        if (iZzu == 0) {
            throw null;
        }
        int i2 = iArr[i];
        if (i2 == 1) {
            zzjgwVar.zzl();
            return null;
        }
        if (i2 == 2 || i2 == 3) {
            return this.zzb.zza(zzjgwVar);
        }
        String strZza = zzjgx.zza(iZzu);
        String strZzr = zzjgwVar.zzr();
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 33 + strZzr.length());
        sb.append("Expecting number, got: ");
        sb.append(strZza);
        sb.append("; at path ");
        sb.append(strZzr);
        throw new zzjba(sb.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final /* synthetic */ void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        zzjgyVar.zzr((Number) obj);
    }
}
