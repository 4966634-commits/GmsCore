package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class ats implements hxl<yss> {
    public static ats j = new ats();
    public final hxl<yss> i = Suppliers.b(new ets());

    public static boolean a() {
        return ((yss) j.get()).zza();
    }

    public static boolean b() {
        return ((yss) j.get()).zzb();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ yss get() {
        return this.i.get();
    }
}
