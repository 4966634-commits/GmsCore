package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
final /* synthetic */ class zzgyt implements Function0 {
    static final /* synthetic */ zzgyt zza = new zzgyt();

    private /* synthetic */ zzgyt() {
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        String strM6253toStringimpl = Duration.m6253toStringimpl(zzgyw.zzB);
        StringBuilder sb = new StringBuilder(String.valueOf(strM6253toStringimpl).length() + 101);
        sb.append("Did not receive WATCH_SETUP_COMPLETE within ");
        sb.append(strM6253toStringimpl);
        sb.append(" after sending COMPANION_SETUP_COMPLETE. Completing step.");
        return sb.toString();
    }
}
