package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class poq extends gnq implements ymq {
    public final List<String> k;
    public final List<ioq> l;
    public krr m;

    public poq(poq poqVar) {
        super(poqVar.i);
        ArrayList arrayList = new ArrayList(poqVar.k.size());
        this.k = arrayList;
        arrayList.addAll(poqVar.k);
        ArrayList arrayList2 = new ArrayList(poqVar.l.size());
        this.l = arrayList2;
        arrayList2.addAll(poqVar.l);
        this.m = poqVar.m;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        krr krrVarD = this.m.d();
        for (int i = 0; i < this.k.size(); i++) {
            if (i < list.size()) {
                krrVarD.e(this.k.get(i), krrVar.b(list.get(i)));
            } else {
                krrVarD.e(this.k.get(i), ioq.P);
            }
        }
        for (ioq ioqVar : this.l) {
            ioq ioqVarB = krrVarD.b(ioqVar);
            if (ioqVarB instanceof epq) {
                ioqVarB = krrVarD.b(ioqVar);
            }
            if (ioqVarB instanceof nmq) {
                return ((nmq) ioqVarB).b();
            }
        }
        return ioq.P;
    }

    @Override // com.oplus.aiunit.vision.gnq, com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return new poq(this);
    }

    public poq(String str, List<ioq> list, List<ioq> list2, krr krrVar) {
        super(str);
        this.k = new ArrayList();
        this.m = krrVar;
        if (!list.isEmpty()) {
            Iterator<ioq> it = list.iterator();
            while (it.hasNext()) {
                this.k.add(it.next().zzf());
            }
        }
        this.l = new ArrayList(list2);
    }
}
