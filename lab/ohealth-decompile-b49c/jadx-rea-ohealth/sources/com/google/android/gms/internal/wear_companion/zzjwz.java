package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
public final class zzjwz {
    static volatile zzjtz zza;
    static volatile zzjua zzb;
    static volatile zzjua zzc;
    static volatile zzjua zzd;
    static volatile zzjtw zze;
    static volatile zzjtw zzf;

    public static void zza(Throwable th) {
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof zzjtr) && !(th instanceof zzjtq) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof zzjto)) {
            th = new zzjtt(th);
        }
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static itl zzb(zzjtc zzjtcVar, itl itlVar) {
        return itlVar;
    }

    public static zzjth zzc(zzjtg zzjtgVar, zzjth zzjthVar) {
        return zzjthVar;
    }

    public static zzjtc zzd(zzjtc zzjtcVar) {
        return zzjtcVar;
    }

    public static zzjtu zze(zzjtu zzjtuVar) {
        return zzjtuVar;
    }

    public static zzjtg zzf(zzjtg zzjtgVar) {
        return zzjtgVar;
    }
}
