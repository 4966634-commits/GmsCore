package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.libraries.wear.companion.watch.screeninfo.ScreenInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final /* synthetic */ class zzag implements Function1 {
    static final /* synthetic */ zzag zza = new zzag();

    private /* synthetic */ zzag() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        ScreenInfo x = (ScreenInfo) obj;
        int i = zzbr.zza;
        Intrinsics.checkNotNullParameter(x, "x");
        return new Boolean(x.isCircular());
    }
}
