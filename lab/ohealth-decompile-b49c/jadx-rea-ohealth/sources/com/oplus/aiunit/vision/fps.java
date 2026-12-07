package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class fps implements hxl<lps> {
    public static fps j = new fps();
    public final hxl<lps> i = Suppliers.b(new jps());

    public static boolean a() {
        return ((lps) j.get()).zza();
    }

    public static boolean b() {
        return ((lps) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ lps get() {
        return this.i.get();
    }
}
