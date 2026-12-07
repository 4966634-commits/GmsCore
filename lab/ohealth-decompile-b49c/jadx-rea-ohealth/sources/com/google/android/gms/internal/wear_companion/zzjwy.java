package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
public enum zzjwy {
    COMPLETE;

    public static Object zza(Throwable th) {
        return new zzjwx(th);
    }

    public static boolean zzb(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean zzc(Object obj) {
        return obj instanceof zzjwx;
    }

    public static Throwable zzd(Object obj) {
        return ((zzjwx) obj).zza;
    }

    public static boolean zze(Object obj, itl itlVar) {
        if (obj == COMPLETE) {
            itlVar.onComplete();
            return true;
        }
        if (obj instanceof zzjwx) {
            itlVar.onError(((zzjwx) obj).zza);
            return true;
        }
        itlVar.onNext(obj);
        return false;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "NotificationLite.Complete";
    }
}
