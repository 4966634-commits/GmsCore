package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzchc implements Function1 {
    static final /* synthetic */ zzchc zza = new zzchc();

    private /* synthetic */ zzchc() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Byte b = (Byte) obj;
        b.byteValue();
        zzche zzcheVar = zzche.zza;
        String str = String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
