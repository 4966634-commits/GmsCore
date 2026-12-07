package com.google.android.libraries.wear.companion.timesync.impl;

import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbla;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzag {
    public static final zzae zza = new zzae(null);
    private final zzbla zzb;
    private final zzbji zzc;
    private final CoroutineDispatcher zzd;

    public zzag(zzbla messageClientSender, zzbji dataClientWriter, CoroutineDispatcher mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(dataClientWriter, "dataClientWriter");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zzb = messageClientSender;
        this.zzc = dataClientWriter;
        this.zzd = mainCoroutineDispatcher;
    }

    public final void zza(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzaf(this, peerId, null), 3, null);
    }
}
