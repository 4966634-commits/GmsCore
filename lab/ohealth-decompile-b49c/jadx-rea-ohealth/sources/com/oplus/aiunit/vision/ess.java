package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class ess implements hxl<kss> {
    public static ess j = new ess();
    public final hxl<kss> i = Suppliers.b(new iss());

    public static boolean a() {
        return ((kss) j.get()).zza();
    }

    public static boolean b() {
        return ((kss) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ kss get() {
        return this.i.get();
    }
}
