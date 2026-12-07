package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcov {
    private final zzcoy zza;
    private final zzcoz zzb;

    public zzcov(zzcoy reader, zzcoz writer) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.zza = reader;
        this.zzb = writer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcov)) {
            return false;
        }
        zzcov zzcovVar = (zzcov) obj;
        return Intrinsics.areEqual(this.zza, zzcovVar.zza) && Intrinsics.areEqual(this.zzb, zzcovVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzcoy zzcoyVar = this.zza;
        int length = zzcoyVar.toString().length();
        zzcoz zzcozVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 19 + zzcozVar.toString().length() + 1);
        sb.append("IO(reader=");
        sb.append(zzcoyVar);
        sb.append(", writer=");
        sb.append(zzcozVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzcoy zza() {
        return this.zza;
    }

    public final zzcoz zzb() {
        return this.zzb;
    }
}
