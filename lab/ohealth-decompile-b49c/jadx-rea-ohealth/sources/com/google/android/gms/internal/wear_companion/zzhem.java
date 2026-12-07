package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
final /* synthetic */ class zzhem implements Function0 {
    static final /* synthetic */ zzhem zza = new zzhem();

    private /* synthetic */ zzhem() {
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        String strM6253toStringimpl = Duration.m6253toStringimpl(zzhep.zzt);
        StringBuilder sb = new StringBuilder(String.valueOf(strM6253toStringimpl).length() + 48);
        sb.append("Failed to reconnect bluetooth within ");
        sb.append(strM6253toStringimpl);
        sb.append(" minute(s).");
        return sb.toString();
    }
}
