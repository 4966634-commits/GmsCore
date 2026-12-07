package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class pps implements hxl<nps> {
    public static pps j = new pps();
    public final hxl<nps> i = Suppliers.b(new tps());

    public static boolean a() {
        return ((nps) j.get()).zza();
    }

    public static boolean b() {
        return ((nps) j.get()).zzb();
    }

    public static boolean c() {
        return ((nps) j.get()).zzc();
    }

    public static boolean d() {
        return ((nps) j.get()).zzd();
    }

    public static boolean e() {
        return ((nps) j.get()).zze();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ nps get() {
        return this.i.get();
    }
}
