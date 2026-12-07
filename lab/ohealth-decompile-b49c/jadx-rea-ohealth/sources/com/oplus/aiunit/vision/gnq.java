package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class gnq implements ymq, ioq {
    public final String i;
    public final Map<String, ioq> j = new HashMap();

    public gnq(String str) {
        this.i = str;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        return "toString".equals(str) ? new woq(this.i) : tnq.a(this, new woq(str), krrVar, list);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final void b(String str, ioq ioqVar) {
        if (ioqVar == null) {
            this.j.remove(str);
        } else {
            this.j.put(str, ioqVar);
        }
    }

    public abstract ioq c(krr krrVar, List<ioq> list);

    public final String d() {
        return this.i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gnq)) {
            return false;
        }
        gnq gnqVar = (gnq) obj;
        String str = this.i;
        if (str != null) {
            return str.equals(gnqVar.i);
        }
        return false;
    }

    public int hashCode() {
        String str = this.i;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final ioq zza(String str) {
        return this.j.containsKey(str) ? this.j.get(str) : ioq.P;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public ioq zzc() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.TRUE;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return tnq.b(this.j);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final boolean zzc(String str) {
        return this.j.containsKey(str);
    }
}
