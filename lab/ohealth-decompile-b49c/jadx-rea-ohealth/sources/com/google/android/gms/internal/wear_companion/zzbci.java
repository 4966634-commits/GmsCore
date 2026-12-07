package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbci extends zzbcr {
    private final String zza;
    private final Class zzb;

    public /* synthetic */ zzbci(String str, Class cls, byte[] bArr) {
        this.zza = str;
        this.zzb = cls;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbcr) {
            zzbcr zzbcrVar = (zzbcr) obj;
            if (this.zza.equals(zzbcrVar.zza()) && this.zzb.equals(zzbcrVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zzb.toString();
        int length = string.length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 27 + length + 1);
        sb.append("RpcSpec{path=");
        sb.append(str);
        sb.append(", payloadType=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcr
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbcr
    public final Class zzb() {
        return this.zzb;
    }
}
