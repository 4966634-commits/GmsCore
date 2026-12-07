package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdkh extends zzdkr {
    private final int zza;

    public zzdkh(int i) {
        super(null);
        this.zza = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdkh) && this.zza == ((zzdkh) obj).zza;
    }

    public final int hashCode() {
        return Integer.hashCode(this.zza);
    }

    public final String toString() {
        int i = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 25);
        sb.append("EuiccError(detailedCode=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }
}
