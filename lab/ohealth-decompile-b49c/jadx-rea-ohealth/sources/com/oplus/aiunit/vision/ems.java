package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class ems implements hxl<nms> {
    public static ems j = new ems();
    public final hxl<nms> i = Suppliers.b(new kms());

    public static boolean a() {
        return ((nms) j.get()).zza();
    }

    public static boolean b() {
        return ((nms) j.get()).zzb();
    }

    public static boolean c() {
        return ((nms) j.get()).zzc();
    }

    public static boolean d() {
        return ((nms) j.get()).zzd();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ nms get() {
        return this.i.get();
    }
}
