package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class zzjww {
    public static final Throwable zza = new zzjwv();

    public static RuntimeException zza(Throwable th) {
        if (th instanceof Error) {
            throw ((Error) th);
        }
        return th instanceof RuntimeException ? (RuntimeException) th : new RuntimeException(th);
    }

    public static Throwable zzb(AtomicReference atomicReference) {
        Throwable th = (Throwable) atomicReference.get();
        Throwable th2 = zza;
        return th != th2 ? (Throwable) atomicReference.getAndSet(th2) : th;
    }
}
