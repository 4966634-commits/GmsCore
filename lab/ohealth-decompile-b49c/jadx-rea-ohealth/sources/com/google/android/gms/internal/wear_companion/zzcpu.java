package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcpu implements zzcoz, Closeable, AutoCloseable {
    public static final zzcpq zza = new zzcpq(null);
    private static final String zzf;
    private final OutputStream zzb;
    private final CoroutineDispatcher zzc;
    private final CoroutineDispatcher zzd;
    private final AtomicBoolean zze;
    private final zzcph zzg;

    static {
        String strZzb = zzbne.zzb("ProtoStreamWriter");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzcpu(OutputStream stream, zzcph errorCallback, CoroutineDispatcher mainDispatcher, CoroutineDispatcher blockingDispatcher) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.zzb = stream;
        this.zzg = errorCallback;
        this.zzc = mainDispatcher;
        this.zzd = blockingDispatcher;
        this.zze = new AtomicBoolean(false);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcoz, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.zze.compareAndSet(false, true)) {
            String str = zzf;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("close", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            this.zzb.close();
            return;
        }
        String str2 = zzf;
        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("already closed", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcoz
    public final SingleValueStream zza(zzjlg message) {
        Intrinsics.checkNotNullParameter(message, "message");
        zzbpe zzbpeVar = new zzbpe(null);
        if (this.zze.get()) {
            throw new IllegalStateException("Attempting to write when the writer is closed");
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzd), null, null, new zzcpt(this, message, zzbpeVar, null), 3, null);
        return zzbpeVar.zzc();
    }

    @VisibleForTesting
    public final OutputStream zzb() {
        return this.zzb;
    }
}
