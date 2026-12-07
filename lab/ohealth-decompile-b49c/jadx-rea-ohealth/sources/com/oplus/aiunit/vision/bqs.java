package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class bqs implements hxl<zps> {
    public static bqs j = new bqs();
    public final hxl<zps> i = Suppliers.b(new fqs());

    public static boolean a() {
        return ((zps) j.get()).zza();
    }

    public static boolean b() {
        return ((zps) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ zps get() {
        return this.i.get();
    }
}
