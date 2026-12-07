package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzenx extends BroadcastReceiver {
    final /* synthetic */ zzeod zza;

    public zzenx(zzeod zzeodVar) {
        this.zza = zzeodVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzeof.zzb;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("[BroadcastReceiver] Connectivity status changed.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        zzeod zzeodVar = this.zza;
        zzenw zzenwVarZzm = zzeodVar.zzm();
        zzeodVar.zzl(zzenwVarZzm.zzb());
        zzeodVar.zzk(zzenwVarZzm.zza());
    }
}
