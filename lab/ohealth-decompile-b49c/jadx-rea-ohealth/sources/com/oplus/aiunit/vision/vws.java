package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.gms.internal.measurement.d1;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class vws extends mls {
    public String d;
    public Set<Integer> e;
    public Map<Integer, a1t> f;
    public Long g;
    public Long h;

    public vws(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
    }

    private final void w(List<com.google.android.gms.internal.measurement.f1> list) {
        com.google.android.gms.internal.measurement.g0 next;
        if (list.isEmpty()) {
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        for (com.google.android.gms.internal.measurement.f1 f1Var : list) {
            String strX = f1Var.X();
            Map<Integer, List<com.google.android.gms.internal.measurement.g0>> mapH0 = (Map) arrayMap.get(strX);
            if (mapH0 == null) {
                mapH0 = l().H0(this.d, strX);
                arrayMap.put(strX, mapH0);
            }
            Iterator<Integer> it = mapH0.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Integer next2 = it.next();
                    int iIntValue = next2.intValue();
                    if (this.e.contains(next2)) {
                        zzj().F().b("Skipping failed audience ID", next2);
                        break;
                    }
                    Iterator<com.google.android.gms.internal.measurement.g0> it2 = mapH0.get(next2).iterator();
                    boolean zK = true;
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        next = it2.next();
                        if (zzj().x(2)) {
                            zzj().F().d("Evaluating filter. audience, filter, property", next2, next.N() ? Integer.valueOf(next.l()) : null, d().g(next.J()));
                            zzj().F().b("Filter definition", j().F(next));
                        }
                        if (!next.N() || next.l() > 256) {
                            break;
                        }
                        aiq aiqVar = new aiq(this, this.d, iIntValue, next);
                        zK = aiqVar.k(this.g, this.h, f1Var, y(iIntValue, next.l()));
                        if (!zK) {
                            this.e.add(next2);
                            break;
                        }
                        t(next2).c(aiqVar);
                    }
                    zzj().G().c("Invalid property filter ID. appId, id", nkr.q(this.d), String.valueOf(next.N() ? Integer.valueOf(next.l()) : null));
                    zK = false;
                    if (!zK) {
                        this.e.add(next2);
                    }
                }
            }
        }
    }

    @NonNull
    private final List<com.google.android.gms.internal.measurement.w0> z() {
        ArrayList arrayList = new ArrayList();
        Set<Integer> setKeySet = this.f.keySet();
        setKeySet.removeAll(this.e);
        for (Integer num : setKeySet) {
            int iIntValue = num.intValue();
            a1t a1tVar = this.f.get(num);
            ise.l(a1tVar);
            com.google.android.gms.internal.measurement.w0 w0VarA = a1tVar.a(iIntValue);
            arrayList.add(w0VarA);
            rnq rnqVarL = l();
            String str = this.d;
            com.google.android.gms.internal.measurement.d1 d1VarO = w0VarA.O();
            rnqVarL.p();
            rnqVarL.i();
            ise.f(str);
            ise.l(d1VarO);
            byte[] bArrJ = d1VarO.j();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrJ);
            try {
                if (rnqVarL.w().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    rnqVarL.zzj().B().b("Failed to insert filter results (got -1). appId", nkr.q(str));
                }
            } catch (SQLiteException e) {
                rnqVarL.zzj().B().c("Error storing filter results. appId", nkr.q(str), e);
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.mls
    public final boolean s() {
        return false;
    }

    public final a1t t(Integer num) {
        if (this.f.containsKey(num)) {
            return this.f.get(num);
        }
        a1t a1tVar = new a1t(this, this.d);
        this.f.put(num, a1tVar);
        return a1tVar;
    }

    @WorkerThread
    public final List<com.google.android.gms.internal.measurement.w0> u(String str, List<com.google.android.gms.internal.measurement.y0> list, List<com.google.android.gms.internal.measurement.f1> list2, Long l, Long l2) {
        return v(str, list, list2, l, l2, false);
    }

    @WorkerThread
    public final List<com.google.android.gms.internal.measurement.w0> v(String str, List<com.google.android.gms.internal.measurement.y0> list, List<com.google.android.gms.internal.measurement.f1> list2, Long l, Long l2, boolean z) {
        boolean z2;
        boolean z3;
        HashSet hashSet;
        Map<Integer, com.google.android.gms.internal.measurement.d1> map;
        List<com.google.android.gms.internal.measurement.e0> list3;
        boolean z4;
        Map<Integer, com.google.android.gms.internal.measurement.d1> map2;
        Iterator it;
        com.google.android.gms.internal.measurement.d1 d1Var;
        Iterator<com.google.android.gms.internal.measurement.x0> it2;
        Long l3;
        HashSet hashSet2;
        Map<Integer, List<Integer>> map3;
        Iterator<Integer> it3;
        ise.f(str);
        ise.l(list);
        ise.l(list2);
        this.d = str;
        this.e = new HashSet();
        this.f = new ArrayMap();
        this.g = l;
        this.h = l2;
        Iterator<com.google.android.gms.internal.measurement.y0> it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(it4.next().a0())) {
                z2 = true;
                break;
            }
        }
        boolean z5 = yns.a() && b().A(this.d, cuq.k0);
        boolean z6 = yns.a() && b().A(this.d, cuq.j0);
        if (z2) {
            rnq rnqVarL = l();
            String str2 = this.d;
            rnqVarL.p();
            rnqVarL.i();
            ise.f(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                rnqVarL.w().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                rnqVarL.zzj().B().c("Error resetting session-scoped event counts. appId", nkr.q(str2), e);
            }
        }
        Map<Integer, List<com.google.android.gms.internal.measurement.e0>> mapP0 = Collections.EMPTY_MAP;
        if (z6 && z5) {
            mapP0 = l().P0(this.d);
        }
        Map<Integer, com.google.android.gms.internal.measurement.d1> mapO0 = l().O0(this.d);
        if (mapO0.isEmpty()) {
            z3 = true;
        } else {
            HashSet hashSet3 = new HashSet(mapO0.keySet());
            if (z2) {
                String str3 = this.d;
                Map<Integer, List<Integer>> mapQ0 = l().Q0(this.d);
                ise.f(str3);
                ise.l(mapO0);
                ArrayMap arrayMap = new ArrayMap();
                if (!mapO0.isEmpty()) {
                    Iterator<Integer> it5 = mapO0.keySet().iterator();
                    while (it5.hasNext()) {
                        Integer next = it5.next();
                        next.intValue();
                        com.google.android.gms.internal.measurement.d1 d1Var2 = mapO0.get(next);
                        List<Integer> list4 = mapQ0.get(next);
                        if (list4 == null || list4.isEmpty()) {
                            hashSet2 = hashSet3;
                            map3 = mapQ0;
                            it3 = it5;
                            arrayMap.put(next, d1Var2);
                        } else {
                            hashSet2 = hashSet3;
                            List<Long> listJ = j().J(d1Var2.X(), list4);
                            if (listJ.isEmpty()) {
                                hashSet3 = hashSet2;
                            } else {
                                d1.a aVarT = d1Var2.w().s().t(listJ);
                                aVarT.w().x(j().J(d1Var2.a0(), list4));
                                ArrayList arrayList = new ArrayList();
                                for (com.google.android.gms.internal.measurement.x0 x0Var : d1Var2.W()) {
                                    Map<Integer, List<Integer>> map4 = mapQ0;
                                    Iterator<Integer> it6 = it5;
                                    if (!list4.contains(Integer.valueOf(x0Var.l()))) {
                                        arrayList.add(x0Var);
                                    }
                                    mapQ0 = map4;
                                    it5 = it6;
                                }
                                map3 = mapQ0;
                                it3 = it5;
                                aVarT.q().r(arrayList);
                                ArrayList arrayList2 = new ArrayList();
                                for (com.google.android.gms.internal.measurement.e1 e1Var : d1Var2.Z()) {
                                    if (!list4.contains(Integer.valueOf(e1Var.I()))) {
                                        arrayList2.add(e1Var);
                                    }
                                }
                                aVarT.u().v(arrayList2);
                                arrayMap.put(next, (com.google.android.gms.internal.measurement.d1) ((com.google.android.gms.internal.measurement.u1) aVarT.zzag()));
                            }
                        }
                        hashSet3 = hashSet2;
                        mapQ0 = map3;
                        it5 = it3;
                    }
                }
                hashSet = hashSet3;
                z3 = true;
                map = arrayMap;
            } else {
                hashSet = hashSet3;
                z3 = true;
                map = mapO0;
            }
            Iterator it7 = hashSet.iterator();
            while (it7.hasNext()) {
                Integer num = (Integer) it7.next();
                num.intValue();
                com.google.android.gms.internal.measurement.d1 d1Var3 = map.get(num);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                com.google.android.gms.internal.measurement.d1 d1Var4 = d1Var3;
                ArrayMap arrayMap2 = new ArrayMap();
                if (d1Var4 != null && d1Var4.l() != 0) {
                    Iterator<com.google.android.gms.internal.measurement.x0> it8 = d1Var4.W().iterator();
                    while (it8.hasNext()) {
                        com.google.android.gms.internal.measurement.x0 next2 = it8.next();
                        if (next2.M()) {
                            d1Var = d1Var4;
                            Integer numValueOf = Integer.valueOf(next2.l());
                            if (next2.L()) {
                                Long lValueOf = Long.valueOf(next2.I());
                                it2 = it8;
                                l3 = lValueOf;
                            } else {
                                it2 = it8;
                                l3 = null;
                            }
                            arrayMap2.put(numValueOf, l3);
                        } else {
                            d1Var = d1Var4;
                            it2 = it8;
                        }
                        it8 = it2;
                        d1Var4 = d1Var;
                    }
                }
                com.google.android.gms.internal.measurement.d1 d1Var5 = d1Var4;
                ArrayMap arrayMap3 = new ArrayMap();
                if (d1Var5 != null && d1Var5.L() != 0) {
                    Iterator<com.google.android.gms.internal.measurement.e1> it9 = d1Var5.Z().iterator();
                    while (it9.hasNext()) {
                        Iterator<com.google.android.gms.internal.measurement.e1> it10 = it9;
                        com.google.android.gms.internal.measurement.e1 next3 = it9.next();
                        if (!next3.N() || next3.l() <= 0) {
                            map2 = map;
                            it = it7;
                        } else {
                            map2 = map;
                            it = it7;
                            arrayMap3.put(Integer.valueOf(next3.I()), Long.valueOf(next3.E(next3.l() - 1)));
                        }
                        it9 = it10;
                        map = map2;
                        it7 = it;
                    }
                }
                Map<Integer, com.google.android.gms.internal.measurement.d1> map5 = map;
                Iterator it11 = it7;
                if (d1Var5 != null) {
                    int i = 0;
                    while (i < (d1Var5.P() << 6)) {
                        if (com.google.android.gms.measurement.internal.o.Z(d1Var5.a0(), i)) {
                            z4 = z5;
                            zzj().F().c("Filter already evaluated. audience ID, filter ID", num, Integer.valueOf(i));
                            bitSet2.set(i);
                            if (com.google.android.gms.measurement.internal.o.Z(d1Var5.X(), i)) {
                                bitSet.set(i);
                            }
                            i++;
                            z5 = z4;
                        } else {
                            z4 = z5;
                        }
                        arrayMap2.remove(Integer.valueOf(i));
                        i++;
                        z5 = z4;
                    }
                }
                boolean z7 = z5;
                com.google.android.gms.internal.measurement.d1 d1Var6 = mapO0.get(num);
                if (z6 && z7 && (list3 = mapP0.get(num)) != null && this.h != null && this.g != null) {
                    for (com.google.android.gms.internal.measurement.e0 e0Var : list3) {
                        int iJ = e0Var.J();
                        Map<Integer, List<com.google.android.gms.internal.measurement.e0>> map6 = mapP0;
                        long jLongValue = this.h.longValue() / 1000;
                        if (e0Var.Q()) {
                            jLongValue = this.g.longValue() / 1000;
                        }
                        if (arrayMap2.containsKey(Integer.valueOf(iJ))) {
                            arrayMap2.put(Integer.valueOf(iJ), Long.valueOf(jLongValue));
                        }
                        if (arrayMap3.containsKey(Integer.valueOf(iJ))) {
                            arrayMap3.put(Integer.valueOf(iJ), Long.valueOf(jLongValue));
                        }
                        mapP0 = map6;
                    }
                }
                this.f.put(num, new a1t(this, this.d, d1Var6, bitSet, bitSet2, arrayMap2, arrayMap3));
                mapO0 = mapO0;
                z5 = z7;
                mapP0 = mapP0;
                map = map5;
                it7 = it11;
            }
        }
        if (!ems.a() || !b().A(null, cuq.d1)) {
            x(list, z3);
            w(list2);
            return z();
        }
        x(list, z);
        if (z) {
            return new ArrayList();
        }
        w(list2);
        return z();
    }

    public final void x(List<com.google.android.gms.internal.measurement.y0> list, boolean z) {
        ArrayMap arrayMap;
        n3t n3tVar;
        vsq vsqVar;
        n7t n7tVar;
        if (list.isEmpty()) {
            return;
        }
        n7t n7tVar2 = null;
        n3t n3tVar2 = new n3t(this);
        ArrayMap arrayMap2 = new ArrayMap();
        for (com.google.android.gms.internal.measurement.y0 y0Var : list) {
            com.google.android.gms.internal.measurement.y0 y0VarA = n3tVar2.a(this.d, y0Var);
            if (y0VarA != null) {
                rnq rnqVarL = l();
                String str = this.d;
                String strA0 = y0VarA.a0();
                vsq vsqVarB0 = rnqVarL.B0(str, y0Var.a0());
                if (vsqVarB0 == null) {
                    rnqVarL.zzj().G().c("Event aggregate wasn't created during raw event logging. appId, event", nkr.q(str), rnqVarL.d().c(strA0));
                    n3tVar = n3tVar2;
                    arrayMap = arrayMap2;
                    vsqVar = new vsq(str, y0Var.a0(), 1L, 1L, 1L, y0Var.W(), 0L, null, null, null, null);
                } else {
                    arrayMap = arrayMap2;
                    n3tVar = n3tVar2;
                    vsqVar = new vsq(vsqVarB0.a, vsqVarB0.b, vsqVarB0.c + 1, vsqVarB0.d + 1, vsqVarB0.e + 1, vsqVarB0.f, vsqVarB0.g, vsqVarB0.h, vsqVarB0.i, vsqVarB0.j, vsqVarB0.k);
                }
                l().P(vsqVar);
                if (ems.a()) {
                    n7tVar = null;
                    if (b().A(null, cuq.d1) && z) {
                        n7tVar2 = null;
                        arrayMap2 = arrayMap;
                    }
                    n3tVar2 = n3tVar;
                } else {
                    n7tVar = null;
                }
                long j = vsqVar.c;
                String strA02 = y0VarA.a0();
                ArrayMap arrayMap3 = arrayMap;
                Map<Integer, List<com.google.android.gms.internal.measurement.e0>> mapF0 = (Map) arrayMap3.get(strA02);
                if (mapF0 == null) {
                    mapF0 = l().F0(this.d, strA02);
                    arrayMap3.put(strA02, mapF0);
                }
                for (Integer num : mapF0.keySet()) {
                    int iIntValue = num.intValue();
                    if (this.e.contains(num)) {
                        zzj().F().b("Skipping failed audience ID", num);
                    } else {
                        Iterator<com.google.android.gms.internal.measurement.e0> it = mapF0.get(num).iterator();
                        boolean z2 = true;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            com.google.android.gms.internal.measurement.e0 next = it.next();
                            b6t b6tVar = new b6t(this, this.d, iIntValue, next);
                            boolean zK = b6tVar.k(this.g, this.h, y0VarA, j, vsqVar, y(iIntValue, next.J()));
                            if (!zK) {
                                this.e.add(num);
                                z2 = zK;
                                break;
                            } else {
                                t(num).c(b6tVar);
                                z2 = zK;
                            }
                        }
                        if (!z2) {
                            this.e.add(num);
                        }
                    }
                }
                n7t n7tVar3 = n7tVar;
                arrayMap2 = arrayMap3;
                n7tVar2 = n7tVar3;
                n3tVar2 = n3tVar;
            } else {
                arrayMap2 = arrayMap2;
                n7tVar2 = n7tVar2;
            }
        }
    }

    public final boolean y(int i, int i2) {
        a1t a1tVar = this.f.get(Integer.valueOf(i));
        if (a1tVar == null) {
            return false;
        }
        return a1tVar.d.get(i2);
    }
}
