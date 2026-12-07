package com.google.android.gms.internal.wear_companion;

import java.io.Serializable;

/* loaded from: classes3.dex */
final class zzjwx implements Serializable {
    final Throwable zza;

    public zzjwx(Throwable th) {
        this.zza = th;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzjwx)) {
            return false;
        }
        Throwable th = this.zza;
        Throwable th2 = ((zzjwx) obj).zza;
        if (th != th2) {
            return th != null && th.equals(th2);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 24);
        sb.append("NotificationLite.Error[");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }
}
