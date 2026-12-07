package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class nqs implements hxl<lqs> {
    public static nqs j = new nqs();
    public final hxl<lqs> i = Suppliers.b(new rqs());

    public static boolean a() {
        return ((lqs) j.get()).zza();
    }

    public static boolean b() {
        return ((lqs) j.get()).zzb();
    }

    public static boolean c() {
        return ((lqs) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ lqs get() {
        return this.i.get();
    }
}
