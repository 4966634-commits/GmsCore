package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzeiq {
    private final zzbkz zza;
    private final Flow zzb;

    public zzeiq(zzbkz messageClientReceiver) {
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        this.zza = messageClientReceiver;
        zzeil zzeilVar = zzeil.zza;
        String pathPrefix = zzsi.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(pathPrefix, "getPath(...)");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "<this>");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        this.zzb = new zzeip(FlowKt.callbackFlow(new zzeik(messageClientReceiver, pathPrefix, null)));
    }

    public final Flow zza() {
        return this.zzb;
    }
}
