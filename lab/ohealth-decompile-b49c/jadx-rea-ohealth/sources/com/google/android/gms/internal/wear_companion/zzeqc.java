package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
public final class zzeqc extends BroadcastReceiver {
    final /* synthetic */ CoroutineScope zza;
    final /* synthetic */ zzeqi zzb;

    public zzeqc(CoroutineScope coroutineScope, zzeqi zzeqiVar) {
        this.zza = coroutineScope;
        this.zzb = zzeqiVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String schemeSpecificPart;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzeqi.zzi;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(intent).length() + 25);
            Objects.toString(intent);
            Iterator<String> it = StringsKt.chunked("Received package intent: ".concat(String.valueOf(intent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Uri data = intent.getData();
        if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this.zza, null, null, new zzeqb(this.zzb, intent, schemeSpecificPart, null), 3, null);
    }
}
