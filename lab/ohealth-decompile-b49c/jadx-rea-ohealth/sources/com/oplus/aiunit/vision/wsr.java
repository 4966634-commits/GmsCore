package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes3.dex */
public final class wsr implements h2t {
    public final /* synthetic */ com.google.android.gms.measurement.internal.d a;

    public wsr(com.google.android.gms.measurement.internal.d dVar) {
        this.a = dVar;
    }

    @Override // com.oplus.aiunit.vision.h2t
    public final void a(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List<String> list, boolean z, boolean z2) {
        int i = gtr.a[zzsVar.ordinal()];
        xkr xkrVarE = i != 1 ? i != 2 ? i != 3 ? i != 4 ? this.a.zzj().E() : this.a.zzj().F() : z ? this.a.zzj().I() : !z2 ? this.a.zzj().H() : this.a.zzj().G() : z ? this.a.zzj().D() : !z2 ? this.a.zzj().C() : this.a.zzj().B() : this.a.zzj().A();
        int size = list.size();
        if (size == 1) {
            xkrVarE.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            xkrVarE.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            xkrVarE.a(str);
        } else {
            xkrVarE.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
