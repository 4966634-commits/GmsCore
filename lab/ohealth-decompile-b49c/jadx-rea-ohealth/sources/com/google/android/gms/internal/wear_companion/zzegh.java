package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.media3.session.SessionToken;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzegh {
    public static final zzege zza = new zzege(null);
    private static final long zzd;
    private final Context zzb;
    private final CoroutineDispatcher zzc;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzd = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public zzegh(Context context, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.zzb = context;
        this.zzc = coroutineDispatcher;
    }

    public final Object zza(SessionToken sessionToken, Function1 function1, Continuation continuation) {
        return BuildersKt.withContext(this.zzc, new zzegg(this, sessionToken, function1, null), continuation);
    }
}
