package com.google.android.gms.wearable;

/* loaded from: classes3.dex */
final class zzj extends ConnectionInfo {
    private final int zza;
    private final String zzb;

    public /* synthetic */ zzj(int i, String str, byte[] bArr) {
        this.zza = i;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ConnectionInfo) {
            ConnectionInfo connectionInfo = (ConnectionInfo) obj;
            if (this.zza == connectionInfo.zza() && this.zzb.equals(connectionInfo.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zza;
        return this.zzb.hashCode() ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(length + 39 + str.length() + 1);
        sb.append("ConnectionInfo{connectionType=");
        sb.append(i);
        sb.append(", nodeId=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.wearable.ConnectionInfo
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.ConnectionInfo
    public final String zzb() {
        return this.zzb;
    }
}
