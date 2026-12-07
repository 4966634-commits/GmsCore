package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class nls implements hxl<vls> {
    public static nls j = new nls();
    public final hxl<vls> i = Suppliers.b(new sls());

    public static boolean a() {
        return ((vls) j.get()).zza();
    }

    public static boolean b() {
        return ((vls) j.get()).zzb();
    }

    public static boolean c() {
        return ((vls) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ vls get() {
        return this.i.get();
    }
}
