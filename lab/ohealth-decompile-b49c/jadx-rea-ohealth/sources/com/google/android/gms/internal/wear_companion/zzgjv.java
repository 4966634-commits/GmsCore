package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgjv implements Function1 {
    static final /* synthetic */ zzgjv zza = new zzgjv();

    private /* synthetic */ zzgjv() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzgnv it = (zzgnv) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new Boolean(it.zza() instanceof zzhoc);
    }
}
