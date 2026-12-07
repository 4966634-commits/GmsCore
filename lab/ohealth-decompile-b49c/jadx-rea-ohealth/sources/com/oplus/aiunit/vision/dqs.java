package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class dqs implements hxl<jqs> {
    public static dqs j = new dqs();
    public final hxl<jqs> i = Suppliers.b(new hqs());

    public static boolean a() {
        return ((jqs) j.get()).zza();
    }

    public static boolean b() {
        return ((jqs) j.get()).zzb();
    }

    public static boolean c() {
        return ((jqs) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ jqs get() {
        return this.i.get();
    }
}
