package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.IntentFilter;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfyf implements zzdsr {
    public static final zzfye zza = new zzfye(null);
    private static final String zzc;
    private final Context zzb;

    static {
        String strZzb = zzbne.zzb("RmIntentReceiverStartup");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzfyf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdsr
    public final void zza() {
        String str = zzc;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("Registering remote intent receiver", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        ContextCompat.registerReceiver(this.zzb, new zzfxy(), new IntentFilter("com.google.android.wearable.intent.action.REMOTE_INTENT"), 2);
    }
}
