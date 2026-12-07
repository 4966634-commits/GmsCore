package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class x0t extends gnq {
    public boolean k;
    public boolean l;
    public final /* synthetic */ ovs m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0t(ovs ovsVar, boolean z, boolean z2) {
        super("log");
        this.m = ovsVar;
        this.k = z;
        this.l = z2;
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        hlr.k("log", 1, list);
        if (list.size() == 1) {
            this.m.k.a(com.google.android.gms.internal.measurement.zzs.INFO, krrVar.b(list.get(0)).zzf(), Collections.EMPTY_LIST, this.k, this.l);
            return ioq.P;
        }
        com.google.android.gms.internal.measurement.zzs zzsVarZza = com.google.android.gms.internal.measurement.zzs.zza(hlr.i(krrVar.b(list.get(0)).zze().doubleValue()));
        String strZzf = krrVar.b(list.get(1)).zzf();
        if (list.size() == 2) {
            this.m.k.a(zzsVarZza, strZzf, Collections.EMPTY_LIST, this.k, this.l);
            return ioq.P;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 2; i < Math.min(list.size(), 5); i++) {
            arrayList.add(krrVar.b(list.get(i)).zzf());
        }
        this.m.k.a(zzsVarZza, strZzf, arrayList, this.k, this.l);
        return ioq.P;
    }
}
