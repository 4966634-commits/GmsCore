package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.internal.zzin;
import java.util.EnumMap;

/* loaded from: classes3.dex */
public final class a {
    public final EnumMap<zzin.zza, zzai> a;

    public a() {
        this.a = new EnumMap<>(zzin.zza.class);
    }

    public static a b(String str) {
        EnumMap enumMap = new EnumMap(zzin.zza.class);
        if (str.length() >= zzin.zza.values().length) {
            int i = 0;
            if (str.charAt(0) == '1') {
                zzin.zza[] zzaVarArrValues = zzin.zza.values();
                int length = zzaVarArrValues.length;
                int i2 = 1;
                while (i < length) {
                    enumMap.put((EnumMap) zzaVarArrValues[i], (zzin.zza) zzai.zza(str.charAt(i2)));
                    i++;
                    i2++;
                }
                return new a(enumMap);
            }
        }
        return new a();
    }

    public final zzai a(zzin.zza zzaVar) {
        zzai zzaiVar = this.a.get(zzaVar);
        return zzaiVar == null ? zzai.UNSET : zzaiVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(zzin.zza zzaVar, int i) {
        zzai zzaiVar = zzai.UNSET;
        if (i == -30) {
            zzaiVar = zzai.TCF;
        } else if (i == -20) {
            zzaiVar = zzai.API;
        } else if (i == -10) {
            zzaiVar = zzai.MANIFEST;
        } else if (i != 0) {
            if (i == 30) {
                zzaiVar = zzai.INITIALIZATION;
            }
        }
        this.a.put((EnumMap<zzin.zza, zzai>) zzaVar, (zzin.zza) zzaiVar);
    }

    public final void d(zzin.zza zzaVar, zzai zzaiVar) {
        this.a.put((EnumMap<zzin.zza, zzai>) zzaVar, (zzin.zza) zzaiVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("1");
        for (zzin.zza zzaVar : zzin.zza.values()) {
            zzai zzaiVar = this.a.get(zzaVar);
            if (zzaiVar == null) {
                zzaiVar = zzai.UNSET;
            }
            sb.append(zzaiVar.zzl);
        }
        return sb.toString();
    }

    public a(EnumMap<zzin.zza, zzai> enumMap) {
        EnumMap<zzin.zza, zzai> enumMap2 = new EnumMap<>(zzin.zza.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
