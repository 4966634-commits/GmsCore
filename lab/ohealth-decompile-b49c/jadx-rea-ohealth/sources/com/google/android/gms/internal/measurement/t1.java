package com.google.android.gms.internal.measurement;

import com.oplus.aiunit.vision.coq;
import com.oplus.aiunit.vision.dmq;
import com.oplus.aiunit.vision.epq;
import com.oplus.aiunit.vision.ioq;
import com.oplus.aiunit.vision.llq;
import com.oplus.aiunit.vision.tkq;
import com.oplus.aiunit.vision.woq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class t1 {
    public static ioq a(zzft$zzd zzft_zzd) {
        if (zzft_zzd == null) {
            return ioq.P;
        }
        int i = p1.a[zzft_zzd.F().ordinal()];
        if (i == 1) {
            return zzft_zzd.N() ? new woq(zzft_zzd.I()) : ioq.c0;
        }
        if (i == 2) {
            return zzft_zzd.M() ? new dmq(Double.valueOf(zzft_zzd.E())) : new dmq(null);
        }
        if (i == 3) {
            return zzft_zzd.L() ? new llq(Boolean.valueOf(zzft_zzd.K())) : new llq(null);
        }
        if (i != 4) {
            if (i == 5) {
                throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
            }
            throw new IllegalStateException("Invalid entity: " + String.valueOf(zzft_zzd));
        }
        List<zzft$zzd> listJ = zzft_zzd.J();
        ArrayList arrayList = new ArrayList();
        Iterator<zzft$zzd> it = listJ.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return new epq(zzft_zzd.H(), arrayList);
    }

    public static ioq b(Object obj) {
        if (obj == null) {
            return ioq.S;
        }
        if (obj instanceof String) {
            return new woq((String) obj);
        }
        if (obj instanceof Double) {
            return new dmq((Double) obj);
        }
        if (obj instanceof Long) {
            return new dmq(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new dmq(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new llq((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            tkq tkqVar = new tkq();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                tkqVar.f(b(it.next()));
            }
            return tkqVar;
        }
        coq coqVar = new coq();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            ioq ioqVarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                coqVar.b((String) string, ioqVarB);
            }
        }
        return coqVar;
    }
}
