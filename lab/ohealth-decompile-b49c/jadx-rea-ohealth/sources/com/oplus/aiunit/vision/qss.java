package com.oplus.aiunit.vision;

import com.google.common.base.Suppliers;

/* loaded from: classes3.dex */
public final class qss implements hxl<wss> {
    public static qss j = new qss();
    public final hxl<wss> i = Suppliers.b(new uss());

    public static boolean a() {
        return ((wss) j.get()).zza();
    }

    public static boolean b() {
        return ((wss) j.get()).zzb();
    }

    public static boolean c() {
        return ((wss) j.get()).zzc();
    }

    @Override // com.oplus.aiunit.vision.hxl
    public final /* synthetic */ wss get() {
        return this.i.get();
    }
}
