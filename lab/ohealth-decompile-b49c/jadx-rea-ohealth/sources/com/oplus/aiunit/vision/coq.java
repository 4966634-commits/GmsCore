package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class coq implements ymq, ioq {
    public final Map<String, ioq> i = new HashMap();

    @Override // com.oplus.aiunit.vision.ioq
    public ioq a(String str, krr krrVar, List<ioq> list) {
        return "toString".equals(str) ? new woq(toString()) : tnq.a(this, new woq(str), krrVar, list);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final void b(String str, ioq ioqVar) {
        if (ioqVar == null) {
            this.i.remove(str);
        } else {
            this.i.put(str, ioqVar);
        }
    }

    public final List<String> c() {
        return new ArrayList(this.i.keySet());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof coq) {
            return this.i.equals(((coq) obj).i);
        }
        return false;
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.i.isEmpty()) {
            for (String str : this.i.keySet()) {
                sb.append(String.format("%s: %s,", str, this.i.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(Consistents.CONTACT_DOS));
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final ioq zza(String str) {
        return this.i.containsKey(str) ? this.i.get(str) : ioq.P;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        coq coqVar = new coq();
        for (Map.Entry<String, ioq> entry : this.i.entrySet()) {
            if (entry.getValue() instanceof ymq) {
                coqVar.i.put(entry.getKey(), entry.getValue());
            } else {
                coqVar.i.put(entry.getKey(), entry.getValue().zzc());
            }
        }
        return coqVar;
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
        return "[object Object]";
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return tnq.b(this.i);
    }

    @Override // com.oplus.aiunit.vision.ymq
    public final boolean zzc(String str) {
        return this.i.containsKey(str);
    }
}
