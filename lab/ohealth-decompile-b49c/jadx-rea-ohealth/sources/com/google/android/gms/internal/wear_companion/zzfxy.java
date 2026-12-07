package com.google.android.gms.internal.wear_companion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.app.JobIntentService;
import com.google.android.libraries.wear.companion.remoteintent.service.OpenRemoteIntentService;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfxy extends BroadcastReceiver {
    public static final zzfxx zza = new zzfxx(null);
    private static final String zzb;

    static {
        String strZzb = zzbne.zzb("RemoteIntentReceiver");
        zzbni.zzb(strZzb);
        zzb = strZzb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null && intent != null) {
            com.google.android.libraries.wear.companion.remoteintent.service.zza zzaVar = OpenRemoteIntentService.zza;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            JobIntentService.enqueueWork(context, (Class<?>) OpenRemoteIntentService.class, 1000, intent);
            return;
        }
        String str = zzb;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Not starting service, context and intent must be non-null", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
    }
}
