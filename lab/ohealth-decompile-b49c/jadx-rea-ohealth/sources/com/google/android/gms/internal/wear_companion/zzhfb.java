package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
final class zzhfb implements Function0 {
    final /* synthetic */ int zza;

    public zzhfb(int i) {
        this.zza = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        int i = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
        sb.append("bondStateReceiver received state: ");
        sb.append(i);
        return sb.toString();
    }
}
