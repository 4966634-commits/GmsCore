package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.oplus.aiunit.vision.axa;
import com.oplus.aiunit.vision.dzq;
import com.oplus.aiunit.vision.gsr;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziiw {
    static final /* synthetic */ zziiw zza = new zziiw();

    private zziiw() {
    }

    public final zzbgj zza(Context context, dzq genericCrossStackLogger, axa listeningExecutorService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(genericCrossStackLogger, "genericCrossStackLogger");
        Intrinsics.checkNotNullParameter(listeningExecutorService, "listeningExecutorService");
        gsr gsrVar = new gsr(context, "watch_faces", listeningExecutorService);
        return new zzbgj(genericCrossStackLogger, gsrVar, CollectionsKt.listOf(gsrVar), com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza.FEATURE_WATCH_FACES);
    }
}
