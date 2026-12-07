package com.google.android.libraries.wear.companion.proxy.service;

import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;

/* loaded from: classes4.dex */
final /* synthetic */ class zzw implements Function0 {
    static final /* synthetic */ zzw zza = new zzw();

    private /* synthetic */ zzw() {
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        return "Shutting down in ".concat(String.valueOf(Duration.m6253toStringimpl(WearProxyService.zzs)));
    }
}
