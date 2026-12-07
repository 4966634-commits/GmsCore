package com.google.android.libraries.wear.companion.setup.status.impl;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes4.dex */
public final class zzg {
    private final MutableSharedFlow zza = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2, null);

    public final MutableSharedFlow zza() {
        return this.zza;
    }

    public final /* synthetic */ SharedFlow zzb() {
        return this.zza;
    }
}
