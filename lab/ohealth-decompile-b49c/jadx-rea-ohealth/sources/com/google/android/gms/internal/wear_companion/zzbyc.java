package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbyc {
    private final int zza;
    private final int zzb;

    public zzbyc(int i, int i2) {
        this.zza = i;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbyc)) {
            return false;
        }
        zzbyc zzbycVar = (zzbyc) obj;
        return this.zza == zzbycVar.zza && this.zzb == zzbycVar.zzb;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.zza) * 31) + Integer.hashCode(this.zzb);
    }

    public final String toString() {
        String strZzc = zzc(this.zza);
        int length = strZzc.length();
        String strZzc2 = zzc(this.zzb);
        StringBuilder sb = new StringBuilder(length + 29 + strZzc2.length() + 1);
        sb.append("BondState(current=");
        sb.append(strZzc);
        sb.append(", previous=");
        sb.append(strZzc2);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final String zzc(int i) {
        switch (i) {
            case 10:
                return "BOND_NONE";
            case 11:
                return "BOND_BONDING";
            case 12:
                return "BOND_BONDED";
            default:
                return "UNKNOWN";
        }
    }
}
