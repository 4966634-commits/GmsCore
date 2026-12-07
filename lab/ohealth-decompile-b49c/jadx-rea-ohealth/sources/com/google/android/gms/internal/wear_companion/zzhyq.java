package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzhyq {
    private final String zza;
    private final Function1 zzb;
    private final CoroutineDispatcher zzc;
    private final String[] zzd;

    public zzhyq(String nodeId, Function1 onTransferRequestReceivedHandler, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(onTransferRequestReceivedHandler, "onTransferRequestReceivedHandler");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = nodeId;
        this.zzb = onTransferRequestReceivedHandler;
        this.zzc = mainDispatcher;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzd = zzbnfVar.zza("WFEditingTransferLstnr", sb.toString());
    }

    public final zzbld zza() {
        return new zzhyp(this, this.zzc);
    }
}
