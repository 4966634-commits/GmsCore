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

/* loaded from: classes3.dex */
public final class zzfpq extends BroadcastReceiver {
    final /* synthetic */ zzfpr zza;

    public zzfpq(zzfpr zzfprVar) {
        this.zza = zzfprVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String schemeSpecificPart;
        String action;
        com.google.android.libraries.wear.companion.phoneapps.zzb zzbVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String str = zzfps.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(intent).length() + 25);
            Objects.toString(intent);
            Iterator<String> it = StringsKt.chunked("Received package intent: ".concat(String.valueOf(intent)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        Uri data = intent.getData();
        if (data == null || (schemeSpecificPart = data.getSchemeSpecificPart()) == null || intent.getBooleanExtra("android.intent.extra.REPLACING", false) || (action = intent.getAction()) == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != 525384130) {
            if (iHashCode != 1544582882 || !action.equals("android.intent.action.PACKAGE_ADDED")) {
                return;
            } else {
                zzbVar = com.google.android.libraries.wear.companion.phoneapps.zzb.zza;
            }
        } else if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
            return;
        } else {
            zzbVar = com.google.android.libraries.wear.companion.phoneapps.zzb.zzb;
        }
        this.zza.zzc.zzb(new com.google.android.libraries.wear.companion.phoneapps.zza(schemeSpecificPart, zzbVar));
    }
}
