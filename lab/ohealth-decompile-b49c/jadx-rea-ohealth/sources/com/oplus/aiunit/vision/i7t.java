package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class i7t extends gnq {
    public final jcs k;
    public final Map<String, gnq> l;

    public i7t(jcs jcsVar) {
        super("require");
        this.l = new HashMap();
        this.k = jcsVar;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        hlr.g("require", 1, list);
        String strZzf = krrVar.b(list.get(0)).zzf();
        if (this.l.containsKey(strZzf)) {
            return this.l.get(strZzf);
        }
        ioq ioqVarA = this.k.a(strZzf);
        if (ioqVarA instanceof gnq) {
            this.l.put(strZzf, (gnq) ioqVarA);
        }
        return ioqVarA;
    }
}
