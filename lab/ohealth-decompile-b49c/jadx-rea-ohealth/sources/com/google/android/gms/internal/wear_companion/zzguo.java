package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzguo implements Function1 {
    static final /* synthetic */ zzguo zza = new zzguo();

    private /* synthetic */ zzguo() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzixx updateDimensions = (zzixx) obj;
        int i = zzgvg.zza;
        Intrinsics.checkNotNullParameter(updateDimensions, "$this$updateDimensions");
        updateDimensions.zzh(zziyd.PHONE_SWITCHING);
        Intrinsics.checkNotNullExpressionValue(updateDimensions, "setSetupType(...)");
        return updateDimensions;
    }
}
