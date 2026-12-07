package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzfaw implements Function1 {
    static final /* synthetic */ zzfaw zza = new zzfaw();

    private /* synthetic */ zzfaw() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzetc it = (zzetc) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strZzb = it.zzb();
        Intrinsics.checkNotNull(strZzb);
        return strZzb;
    }
}
