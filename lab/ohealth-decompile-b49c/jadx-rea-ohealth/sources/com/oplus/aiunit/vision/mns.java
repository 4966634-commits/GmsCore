package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class mns implements hxl<sns> {
    public static mns j = new mns();
    public final hxl<sns> i = Suppliers.b(new qns());

    public static boolean a() {
        return ((sns) j.get()).zza();
    }

    public static boolean b() {
        return ((sns) j.get()).zzb();
    }

    public static boolean c() {
        return ((sns) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ sns get() {
        return this.i.get();
    }
}
