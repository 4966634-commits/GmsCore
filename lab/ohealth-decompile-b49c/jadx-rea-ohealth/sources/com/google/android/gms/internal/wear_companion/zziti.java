package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zziti extends zzitg {
    private static final Map zza;
    private final zziqt zzb;
    private final String zzc;

    static {
        EnumMap enumMap = new EnumMap(zziqt.class);
        for (zziqt zziqtVar : zziqt.values()) {
            zziti[] zzitiVarArr = new zziti[10];
            for (int i = 0; i < 10; i++) {
                zzitiVarArr[i] = new zziti(i, zziqtVar, zziqu.zza());
            }
            enumMap.put((EnumMap) zziqtVar, (zziqt) zzitiVarArr);
        }
        zza = Collections.unmodifiableMap(enumMap);
    }

    private zziti(int i, zziqt zziqtVar, zziqu zziquVar) {
        String string;
        super(zziquVar, i);
        zzitq.zza(zziqtVar, "format char");
        this.zzb = zziqtVar;
        if (zziquVar.zze()) {
            string = zziqtVar.zze();
        } else {
            int iZzb = zziqtVar.zzb();
            iZzb = zziquVar.zzk() ? iZzb & 65503 : iZzb;
            StringBuilder sb = new StringBuilder("%");
            zziquVar.zzl(sb);
            sb.append((char) iZzb);
            string = sb.toString();
        }
        this.zzc = string;
    }

    public static zziti zza(int i, zziqt zziqtVar, zziqu zziquVar) {
        if (i >= 10 || !zziquVar.zze()) {
            return new zziti(i, zziqtVar, zziquVar);
        }
        zziti[] zzitiVarArr = (zziti[]) zza.get(zziqtVar);
        zzitq.zza(zzitiVarArr, "default parameter");
        return zzitiVarArr[i];
    }

    @Override // com.google.android.gms.internal.wear_companion.zzitg
    public final void zzb(zzith zzithVar, Object obj) {
        zzithVar.zzc(obj, this.zzb, zzd());
    }
}
