package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class yns implements hxl<zos> {
    public static yns j = new yns();
    public final hxl<zos> i = Suppliers.b(new xos());

    public static boolean a() {
        return ((zos) j.get()).zza();
    }

    public static boolean b() {
        return ((zos) j.get()).zzb();
    }

    public static boolean c() {
        return ((zos) j.get()).zzc();
    }

    public static boolean d() {
        return ((zos) j.get()).zzd();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ zos get() {
        return this.i.get();
    }
}
