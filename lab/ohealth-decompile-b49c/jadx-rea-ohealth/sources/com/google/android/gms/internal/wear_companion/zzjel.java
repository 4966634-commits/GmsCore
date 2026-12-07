package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjel extends zzjbm {
    private static final zzjbn zza = new zzjej(zzjbj.DOUBLE);
    private final zzjal zzb;
    private final zzjbk zzc;

    public /* synthetic */ zzjel(zzjal zzjalVar, zzjbk zzjbkVar, byte[] bArr) {
        this.zzb = zzjalVar;
        this.zzc = zzjbkVar;
    }

    public static zzjbn zzc(zzjbk zzjbkVar) {
        return zzjbkVar == zzjbj.DOUBLE ? zza : new zzjej(zzjbkVar);
    }

    private final Object zzd(zzjgw zzjgwVar, int i) throws IOException {
        int[] iArr = zzjek.zza;
        if (i == 0) {
            throw null;
        }
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            zzjgwVar.zzc();
            return new ArrayList();
        }
        if (i2 != 2) {
            return null;
        }
        zzjgwVar.zze();
        return new zzjdb();
    }

    private final Object zzf(zzjgw zzjgwVar, int i) throws IOException {
        int[] iArr = zzjek.zza;
        if (i == 0) {
            throw null;
        }
        int i2 = iArr[i - 1];
        if (i2 == 3) {
            return zzjgwVar.zzj();
        }
        if (i2 == 4) {
            return this.zzc.zza(zzjgwVar);
        }
        if (i2 == 5) {
            return Boolean.valueOf(zzjgwVar.zzk());
        }
        if (i2 != 6) {
            throw new IllegalStateException("Unexpected token: ".concat(String.valueOf(zzjgx.zza(i))));
        }
        zzjgwVar.zzl();
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final Object zza(zzjgw zzjgwVar) throws IOException {
        int iZzu = zzjgwVar.zzu();
        Object objZzd = zzd(zzjgwVar, iZzu);
        if (objZzd == null) {
            return zzf(zzjgwVar, iZzu);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzjgwVar.zzg()) {
                String strZzi = objZzd instanceof Map ? zzjgwVar.zzi() : null;
                int iZzu2 = zzjgwVar.zzu();
                Object objZzd2 = zzd(zzjgwVar, iZzu2);
                Object objZzf = objZzd2 == null ? zzf(zzjgwVar, iZzu2) : objZzd2;
                if (objZzd instanceof List) {
                    ((List) objZzd).add(objZzf);
                } else {
                    ((Map) objZzd).put(strZzi, objZzf);
                }
                if (objZzd2 != null) {
                    arrayDeque.addLast(objZzd);
                    objZzd = objZzf;
                }
            } else {
                if (objZzd instanceof List) {
                    zzjgwVar.zzd();
                } else {
                    zzjgwVar.zzf();
                }
                if (arrayDeque.isEmpty()) {
                    return objZzd;
                }
                objZzd = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbm
    public final void zzb(zzjgy zzjgyVar, Object obj) throws IOException {
        if (obj == null) {
            zzjgyVar.zzs();
            return;
        }
        zzjbm zzjbmVarZzb = this.zzb.zzb(zzjgu.zzd(obj.getClass()));
        if (!(zzjbmVarZzb instanceof zzjel)) {
            zzjbmVarZzb.zzb(zzjgyVar, obj);
        } else {
            zzjgyVar.zzj();
            zzjgyVar.zzk();
        }
    }
}
