package com.google.android.libraries.wear.companion.accounts.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzh extends zzj {
    private final int zza;
    private final String zzb;

    public zzh(int i, String str) {
        super(null);
        this.zza = i;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzh)) {
            return false;
        }
        zzh zzhVar = (zzh) obj;
        return this.zza == zzhVar.zza && Intrinsics.areEqual(this.zzb, zzhVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.zza) * 31;
        String str = this.zzb;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 1);
        sb.append("Failure(smartSetupErrorCode=");
        sb.append(i);
        sb.append(", smartSetupErrorMessage=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
