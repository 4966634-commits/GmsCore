package com.google.android.libraries.wear.companion.dumplogger.writer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdbr;
import com.google.android.gms.internal.wear_companion.zzdss;
import com.google.android.gms.internal.wear_companion.zzdsu;
import com.google.android.gms.internal.wear_companion.zzjxg;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/dumplogger/writer/DumpLogReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "writer", "Lcom/google/android/libraries/wear/companion/dumplogger/writer/DumpLogWriter;", "getWriter", "()Lcom/google/android/libraries/wear/companion/dumplogger/writer/DumpLogWriter;", "setWriter", "(Lcom/google/android/libraries/wear/companion/dumplogger/writer/DumpLogWriter;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "ReceiverSubcomponent", "java.com.google.android.libraries.wear.companion.dumplogger.writer_writer"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DumpLogReceiver extends BroadcastReceiver {
    public zzd zza;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        zzdss zzdssVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(DumpLogReceiver.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        if (!Intrinsics.areEqual(intent.getAction(), "com.google.android.libraries.wear.companion.dumplogger.ACTION_LOG")) {
            String str = zzc.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Unknown action: ".concat(String.valueOf(intent.getAction())), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("com.google.android.libraries.wear.companion.dumplogger.EXTRA_LOG_MSG");
        if (parcelableExtra == null) {
            throw new IllegalStateException("Missing required extra: log message");
        }
        zzdbr zzdbrVar = (zzdbr) parcelableExtra;
        zzd zzdVar = this.zza;
        if (zzdVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("writer");
            zzdVar = null;
        }
        zzdVar.zzb(zzdbrVar.zza());
    }
}
