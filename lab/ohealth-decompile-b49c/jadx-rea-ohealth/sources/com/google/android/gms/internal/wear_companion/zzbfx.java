package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

@WorkerThread
/* loaded from: classes3.dex */
public interface zzbfx {
    public static final Duration zza = Duration.ofSeconds(15);

    int zza(List list) throws IOException;

    long zzb(zzbfq zzbfqVar) throws IOException;
}
