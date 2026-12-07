package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.WorkerThread;
import java.io.File;

/* loaded from: classes3.dex */
public final class zzbgw {
    private final String zza;
    private final Context zzb;
    private volatile File zzc;

    @AnyThread
    @Deprecated
    public zzbgw(Context context, String str) {
        this.zzb = context.getApplicationContext();
        this.zza = str;
    }

    @WorkerThread
    public final File zza() {
        if (this.zzc == null) {
            Context context = this.zzb;
            this.zzc = new File(context.getFilesDir(), this.zza);
        }
        return this.zzc;
    }
}
