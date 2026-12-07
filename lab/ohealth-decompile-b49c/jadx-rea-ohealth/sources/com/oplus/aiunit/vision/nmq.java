package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class nmq implements ioq {
    public final ioq i;
    public final String j;

    public nmq() {
        this.i = ioq.P;
        this.j = "return";
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public final ioq b() {
        return this.i;
    }

    public final String c() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nmq)) {
            return false;
        }
        nmq nmqVar = (nmq) obj;
        return this.j.equals(nmqVar.j) && this.i.equals(nmqVar.i);
    }

    public final int hashCode() {
        return (this.j.hashCode() * 31) + this.i.hashCode();
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return new nmq(this.j, this.i.zzc());
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }

    public nmq(String str) {
        this.i = ioq.P;
        this.j = str;
    }

    public nmq(String str, ioq ioqVar) {
        this.i = ioqVar;
        this.j = str;
    }
}
