package com.google.android.gms.internal.wear_companion;

import java.io.Closeable;

/* loaded from: classes3.dex */
public final class zzits implements Closeable, AutoCloseable {
    private static final ThreadLocal zza = new zzitr();
    private int zzb = 0;

    public static int zza() {
        return zzd().zzb;
    }

    public static zzits zzc() {
        zzits zzitsVarZzd = zzd();
        int i = zzitsVarZzd.zzb + 1;
        zzitsVarZzd.zzb = i;
        if (i != 0) {
            return zzitsVarZzd;
        }
        throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
    }

    private static zzits zzd() {
        return (zzits) zza.get();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.zzb;
        if (i <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.zzb = i - 1;
    }

    public final int zzb() {
        return this.zzb;
    }
}
