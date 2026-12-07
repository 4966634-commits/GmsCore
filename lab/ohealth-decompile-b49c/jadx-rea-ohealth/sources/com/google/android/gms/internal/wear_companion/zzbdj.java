package com.google.android.gms.internal.wear_companion;

import java.util.Arrays;

/* loaded from: classes3.dex */
final class zzbdj extends zzbeo {
    private final byte[] zzf;
    private final long zzg;

    public /* synthetic */ zzbdj(byte[] bArr, long j, byte[] bArr2) {
        this.zzf = bArr;
        this.zzg = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbeo) {
            zzbeo zzbeoVar = (zzbeo) obj;
            if (Arrays.equals(this.zzf, zzbeoVar instanceof zzbdj ? ((zzbdj) zzbeoVar).zzf : zzbeoVar.zza()) && this.zzg == zzbeoVar.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Arrays.hashCode(this.zzf) ^ 1000003;
        long j = this.zzg;
        return ((int) (j ^ (j >>> 32))) ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = Arrays.toString(this.zzf);
        int length = String.valueOf(string).length();
        long j = this.zzg;
        StringBuilder sb = new StringBuilder(length + 44 + String.valueOf(j).length() + 1);
        sb.append("PhotoDataRow{thumbnailBlob=");
        sb.append(string);
        sb.append(", displayPhotoId=");
        sb.append(j);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeo
    public final byte[] zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeo
    public final long zzb() {
        return this.zzg;
    }
}
