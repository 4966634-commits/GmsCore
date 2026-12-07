package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class wns implements hxl<uns> {
    public static wns j = new wns();
    public final hxl<uns> i = Suppliers.b(new vos());

    public static boolean a() {
        return ((uns) j.get()).zza();
    }

    public static boolean b() {
        return ((uns) j.get()).zzb();
    }

    public static boolean c() {
        return ((uns) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ uns get() {
        return this.i.get();
    }
}
