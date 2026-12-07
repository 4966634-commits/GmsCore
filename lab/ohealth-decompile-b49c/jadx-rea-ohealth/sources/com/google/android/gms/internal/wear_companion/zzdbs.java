package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.wear.companion.dumplogger.writer.DumpLogReceiver;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdbs {
    private final Context zza;

    public zzdbs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.zza = context;
    }

    public final void zza(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Context context = this.zza;
        Intent intent = new Intent(context, (Class<?>) DumpLogReceiver.class);
        intent.setAction("com.google.android.libraries.wear.companion.dumplogger.ACTION_LOG");
        intent.putExtra("com.google.android.libraries.wear.companion.dumplogger.EXTRA_LOG_MSG", new zzdbr(msg));
        context.sendBroadcast(intent);
    }
}
