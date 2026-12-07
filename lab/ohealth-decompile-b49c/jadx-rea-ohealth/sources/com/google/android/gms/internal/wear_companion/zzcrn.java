package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.WearBackupClient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzcrn {
    private final WearBackupClient zza;
    private final CoroutineDispatcher zzb;

    public zzcrn(WearBackupClient wearBackupClient, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(wearBackupClient, "wearBackupClient");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = wearBackupClient;
        this.zzb = mainDispatcher;
    }

    public final Flow zza(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        return FlowKt.callbackFlow(new zzcrm(this, nodeId, null));
    }
}
