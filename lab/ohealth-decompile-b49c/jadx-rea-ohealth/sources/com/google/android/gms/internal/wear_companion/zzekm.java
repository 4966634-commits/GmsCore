package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzekm {
    private final zzeld zza;
    private final Integer zzb;

    public zzekm(zzeld tokenHash, Integer num) {
        Intrinsics.checkNotNullParameter(tokenHash, "tokenHash");
        this.zza = tokenHash;
        this.zzb = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzekm)) {
            return false;
        }
        zzekm zzekmVar = (zzekm) obj;
        return Intrinsics.areEqual(this.zza, zzekmVar.zza) && Intrinsics.areEqual(this.zzb, zzekmVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        Integer num = this.zzb;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        zzeld zzeldVar = this.zza;
        int length = zzeldVar.toString().length();
        Integer num = this.zzb;
        StringBuilder sb = new StringBuilder(length + 40 + String.valueOf(num).length() + 1);
        sb.append("MediaNotificationValue(tokenHash=");
        sb.append(zzeldVar);
        sb.append(", icon=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public final zzeld zza() {
        return this.zza;
    }

    public final Integer zzb() {
        return this.zzb;
    }
}
