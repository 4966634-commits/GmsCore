package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class rps implements hxl<xps> {
    public static rps j = new rps();
    public final hxl<xps> i = Suppliers.b(new vps());

    public static boolean a() {
        return ((xps) j.get()).zza();
    }

    public static boolean b() {
        return ((xps) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ xps get() {
        return this.i.get();
    }
}
