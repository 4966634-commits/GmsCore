package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final /* synthetic */ class tnq {
    public static ioq a(ymq ymqVar, ioq ioqVar, krr krrVar, List<ioq> list) {
        if (ymqVar.zzc(ioqVar.zzf())) {
            ioq ioqVarZza = ymqVar.zza(ioqVar.zzf());
            if (ioqVarZza instanceof gnq) {
                return ((gnq) ioqVarZza).c(krrVar, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", ioqVar.zzf()));
        }
        if (!"hasOwnProperty".equals(ioqVar.zzf())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", ioqVar.zzf()));
        }
        hlr.g("hasOwnProperty", 1, list);
        return ymqVar.zzc(krrVar.b(list.get(0)).zzf()) ? ioq.a0 : ioq.b0;
    }

    public static Iterator<ioq> b(Map<String, ioq> map) {
        return new pnq(map.keySet().iterator());
    }
}
