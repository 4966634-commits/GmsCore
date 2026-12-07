package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
final class zzhfa implements Function0 {
    final /* synthetic */ boolean zza;

    public zzhfa(boolean z) {
        this.zza = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        boolean z = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 24);
        sb.append("Bluetooth bond removed: ");
        sb.append(z);
        return sb.toString();
    }
}
