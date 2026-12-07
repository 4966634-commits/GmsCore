package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class wms implements hxl<dns> {
    public static wms j = new wms();
    public final hxl<dns> i = Suppliers.b(new ans());

    public static boolean a() {
        return ((dns) j.get()).zza();
    }

    public static boolean b() {
        return ((dns) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ dns get() {
        return this.i.get();
    }
}
