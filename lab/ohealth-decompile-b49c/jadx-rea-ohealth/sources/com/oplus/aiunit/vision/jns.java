package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class jns implements hxl<gns> {
    public static jns j = new jns();
    public final hxl<gns> i = Suppliers.b(new ons());

    public static boolean a() {
        return ((gns) j.get()).zza();
    }

    public static boolean b() {
        return ((gns) j.get()).zzb();
    }

    public static boolean c() {
        return ((gns) j.get()).zzc();
    }

    public static boolean d() {
        return ((gns) j.get()).zzd();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ gns get() {
        return this.i.get();
    }
}
