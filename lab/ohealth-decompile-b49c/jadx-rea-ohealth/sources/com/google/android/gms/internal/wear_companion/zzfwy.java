package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
public final class zzfwy extends BroadcastReceiver {
    final /* synthetic */ Ref.IntRef zza;
    final /* synthetic */ CancellableContinuation zzb;
    final /* synthetic */ zzfwz zzc;

    public zzfwy(Ref.IntRef intRef, CancellableContinuation cancellableContinuation, zzfwz zzfwzVar) {
        this.zza = intRef;
        this.zzb = cancellableContinuation;
        this.zzc = zzfwzVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzfxa.zza;
        if (Log.isLoggable(str, 4)) {
            Ref.IntRef intRef = this.zza;
            int resultCode = getResultCode();
            int i = intRef.element;
            StringBuilder sb = new StringBuilder(String.valueOf(resultCode).length() + 64 + String.valueOf(i).length() + 3);
            sb.append("Received partial response with result code: ");
            sb.append(resultCode);
            sb.append(", remaining count: {");
            sb.append(i);
            sb.append("-1}");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        Ref.IntRef intRef2 = this.zza;
        int i2 = intRef2.element - 1;
        intRef2.element = i2;
        if (i2 == 0 || getResultCode() != -1) {
            context.unregisterReceiver(this);
            CancellableContinuation cancellableContinuation = this.zzb;
            Result.Companion companion = Result.INSTANCE;
            int resultCode2 = getResultCode();
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(resultCode2 != -1 ? resultCode2 != 0 ? resultCode2 != 1 ? resultCode2 != 2 ? resultCode2 != 3 ? resultCode2 != 4 ? zzaej.ERROR_GENERIC_FAILURE : zzaej.ERROR_NO_SERVICE : zzaej.ERROR_NULL_PDU : zzaej.ERROR_RADIO_OFF : zzaej.ERROR_GENERIC_FAILURE : zzaej.ERROR_CANCELLED : zzaej.RESULT_OK));
        }
    }
}
