package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzedi implements Function1 {
    static final /* synthetic */ zzedi zza = new zzedi();

    private /* synthetic */ zzedi() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        zzehw it = (zzehw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strZza = it.zza();
        Boolean boolZzj = it.zzj();
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 21 + String.valueOf(boolZzj).length() + 1);
        sb.append("{pkg=");
        sb.append(strZza);
        sb.append(", playWhenReady=");
        sb.append(boolZzj);
        sb.append("}");
        return sb.toString();
    }
}
