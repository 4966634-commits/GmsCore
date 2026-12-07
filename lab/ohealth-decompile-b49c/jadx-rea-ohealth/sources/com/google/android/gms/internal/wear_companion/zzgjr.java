package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgjr implements Function1 {
    static final /* synthetic */ zzgjr zza = new zzgjr();

    private /* synthetic */ zzgjr() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzgnv it = (zzgnv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Boolean(it.zza() instanceof zzhob);
    }
}
