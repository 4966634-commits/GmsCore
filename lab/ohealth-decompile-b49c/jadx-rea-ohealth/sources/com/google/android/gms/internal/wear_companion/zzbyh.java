package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzbyh extends BroadcastReceiver {
    final /* synthetic */ CancellableContinuation zza;

    public zzbyh(CancellableContinuation cancellableContinuation) {
        this.zza = cancellableContinuation;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzbyw.zzh;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("ACTION_PAIRING_REQUEST received.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        context.unregisterReceiver(this);
        CancellableContinuation cancellableContinuation = this.zza;
        Result.Companion companion = Result.INSTANCE;
        cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
    }
}
