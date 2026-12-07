package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeim {
    private final zzaac zza;
    private final String zzb;
    private final int zzc;

    public zzeim(zzaac watchRequest, String nodeId, int i) {
        Intrinsics.checkNotNullParameter(watchRequest, "watchRequest");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zza = watchRequest;
        this.zzb = nodeId;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeim)) {
            return false;
        }
        zzeim zzeimVar = (zzeim) obj;
        return Intrinsics.areEqual(this.zza, zzeimVar.zza) && Intrinsics.areEqual(this.zzb, zzeimVar.zzb) && this.zzc == zzeimVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + Integer.hashCode(this.zzc);
    }

    public final String toString() {
        zzaac zzaacVar = this.zza;
        int length = String.valueOf(zzaacVar).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        int i = this.zzc;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 12 + String.valueOf(i).length() + 1);
        sb.append("IncomingRequest(watchRequest=");
        sb.append(zzaacVar);
        sb.append(", nodeId=");
        sb.append(str);
        sb.append(", messageId=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final zzaac zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
