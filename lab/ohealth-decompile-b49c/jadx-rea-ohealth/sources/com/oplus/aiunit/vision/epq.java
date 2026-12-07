package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class epq implements ioq {
    public final String i;
    public final ArrayList<ioq> j;

    public epq(String str, List<ioq> list) {
        this.i = str;
        ArrayList<ioq> arrayList = new ArrayList<>();
        this.j = arrayList;
        arrayList.addAll(list);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final String b() {
        return this.i;
    }

    public final ArrayList<ioq> c() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof epq)) {
            return false;
        }
        epq epqVar = (epq) obj;
        String str = this.i;
        if (str == null ? epqVar.i != null : !str.equals(epqVar.i)) {
            return false;
        }
        ArrayList<ioq> arrayList = this.j;
        return arrayList != null ? arrayList.equals(epqVar.j) : epqVar.j == null;
    }

    public final int hashCode() {
        String str = this.i;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        ArrayList<ioq> arrayList = this.j;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }
}
