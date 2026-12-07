package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.e1;
import com.google.android.gms.internal.measurement.w0;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a1t {
    public String a;
    public boolean b;
    public com.google.android.gms.internal.measurement.d1 c;
    public BitSet d;
    public BitSet e;
    public Map<Integer, Long> f;
    public Map<Integer, List<Long>> g;
    public final /* synthetic */ vws h;

    @NonNull
    public final com.google.android.gms.internal.measurement.w0 a(int i) {
        ArrayList arrayList;
        List list;
        w0.a aVarK = com.google.android.gms.internal.measurement.w0.K();
        aVarK.q(i);
        aVarK.t(this.b);
        com.google.android.gms.internal.measurement.d1 d1Var = this.c;
        if (d1Var != null) {
            aVarK.s(d1Var);
        }
        d1.a aVarX = com.google.android.gms.internal.measurement.d1.T().t(com.google.android.gms.measurement.internal.o.I(this.d)).x(com.google.android.gms.measurement.internal.o.I(this.e));
        if (this.f == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(this.f.size());
            for (Integer num : this.f.keySet()) {
                int iIntValue = num.intValue();
                Long l = this.f.get(num);
                if (l != null) {
                    arrayList.add((com.google.android.gms.internal.measurement.x0) ((com.google.android.gms.internal.measurement.u1) com.google.android.gms.internal.measurement.x0.J().q(iIntValue).r(l.longValue()).zzag()));
                }
            }
        }
        if (arrayList != null) {
            aVarX.r(arrayList);
        }
        if (this.g == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList2 = new ArrayList(this.g.size());
            for (Integer num2 : this.g.keySet()) {
                e1.a aVarQ = com.google.android.gms.internal.measurement.e1.K().q(num2.intValue());
                List<Long> list2 = this.g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    aVarQ.r(list2);
                }
                arrayList2.add((com.google.android.gms.internal.measurement.e1) ((com.google.android.gms.internal.measurement.u1) aVarQ.zzag()));
            }
            list = arrayList2;
        }
        aVarX.v(list);
        aVarK.r(aVarX);
        return (com.google.android.gms.internal.measurement.w0) ((com.google.android.gms.internal.measurement.u1) aVarK.zzag());
    }

    public final void c(@NonNull qiq qiqVar) {
        int iA = qiqVar.a();
        Boolean bool = qiqVar.c;
        if (bool != null) {
            this.e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = qiqVar.d;
        if (bool2 != null) {
            this.d.set(iA, bool2.booleanValue());
        }
        if (qiqVar.e != null) {
            Long l = this.f.get(Integer.valueOf(iA));
            long jLongValue = qiqVar.e.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.f.put(Integer.valueOf(iA), Long.valueOf(jLongValue));
            }
        }
        if (qiqVar.f != null) {
            List<Long> arrayList = this.g.get(Integer.valueOf(iA));
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.g.put(Integer.valueOf(iA), arrayList);
            }
            if (qiqVar.j()) {
                arrayList.clear();
            }
            if (yns.a() && this.h.b().A(this.a, cuq.k0) && qiqVar.i()) {
                arrayList.clear();
            }
            if (!yns.a() || !this.h.b().A(this.a, cuq.k0)) {
                arrayList.add(Long.valueOf(qiqVar.f.longValue() / 1000));
                return;
            }
            long jLongValue2 = qiqVar.f.longValue() / 1000;
            if (arrayList.contains(Long.valueOf(jLongValue2))) {
                return;
            }
            arrayList.add(Long.valueOf(jLongValue2));
        }
    }

    public a1t(vws vwsVar, String str) {
        this.h = vwsVar;
        this.a = str;
        this.b = true;
        this.d = new BitSet();
        this.e = new BitSet();
        this.f = new ArrayMap();
        this.g = new ArrayMap();
    }

    public a1t(vws vwsVar, String str, com.google.android.gms.internal.measurement.d1 d1Var, BitSet bitSet, BitSet bitSet2, Map<Integer, Long> map, Map<Integer, Long> map2) {
        this.h = vwsVar;
        this.a = str;
        this.d = bitSet;
        this.e = bitSet2;
        this.f = map;
        this.g = new ArrayMap();
        if (map2 != null) {
            for (Integer num : map2.keySet()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(map2.get(num));
                this.g.put(num, arrayList);
            }
        }
        this.b = false;
        this.c = d1Var;
    }
}
