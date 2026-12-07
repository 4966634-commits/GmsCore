package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzs extends zzt {
    private final long zza;
    private final Integer zzb;

    public zzs(long j, Integer num) {
        super(null);
        this.zza = j;
        this.zzb = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzs) && this.zza == ((zzs) obj).zza && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Long.hashCode(this.zza) * 31;
    }

    public final String toString() {
        long j = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 41);
        sb.append("Periodic [interval = ");
        sb.append(j);
        sb.append("s, repeat = ");
        sb.append((Object) "forever");
        sb.append("]");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }
}
