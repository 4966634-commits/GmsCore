package com.google.android.libraries.wear.companion.watch.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzd {
    private zzd() {
        throw null;
    }

    public final void zza(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intent intent = new Intent(appContext, (Class<?>) PairedWatchesBroadcastReceiver.class);
        intent.setAction("com.google.android.libraries.wear.companion.watch.impl.ACTION_WATCH_PAIRED");
        appContext.sendBroadcast(intent);
    }

    public /* synthetic */ zzd(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
