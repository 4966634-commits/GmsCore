package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class zzggd {
    final /* synthetic */ zzggv zza;
    private final Flow zzb;
    private boolean zzc = true;

    public zzggd(zzggv zzggvVar, long j, long j2) {
        this.zza = zzggvVar;
        String[] strArr = zzggvVar.zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("[HB] Starting requesting heartbeats from watch ".concat(String.valueOf(zzggvVar.zzH)), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        this.zzb = FlowKt.shareIn(FlowKt.channelFlow(new zzggc(this, this.zza, j2, CoroutineScopeKt.CoroutineScope(this.zza.zzk), j, null)), this.zza.zzK, SharingStarted.INSTANCE.getEagerly(), 1);
    }

    public final Flow zza() {
        return this.zzb;
    }

    public final boolean zzb() {
        return this.zzc;
    }

    public final void zzc(boolean z) {
        this.zzc = false;
    }
}
