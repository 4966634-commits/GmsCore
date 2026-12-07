package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class tms implements hxl<qms> {
    public static tms j = new tms();
    public final hxl<qms> i = Suppliers.b(new yms());

    public static boolean a() {
        return ((qms) j.get()).zza();
    }

    public static boolean b() {
        return ((qms) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ qms get() {
        return this.i.get();
    }
}
