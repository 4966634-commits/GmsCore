package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class oss implements hxl<mss> {
    public static oss j = new oss();
    public final hxl<mss> i = Suppliers.b(new sss());

    public static boolean a() {
        return ((mss) j.get()).zza();
    }

    public static boolean b() {
        return ((mss) j.get()).zzb();
    }

    public static boolean c() {
        return ((mss) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ mss get() {
        return this.i.get();
    }
}
