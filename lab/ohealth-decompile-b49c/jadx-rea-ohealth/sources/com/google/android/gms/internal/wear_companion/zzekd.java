package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzekd {
    private final String zza;
    private final long zzb;

    public zzekd(String content, long j) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.zza = content;
        this.zzb = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzekd)) {
            return false;
        }
        zzekd zzekdVar = (zzekd) obj;
        return Intrinsics.areEqual(this.zza, zzekdVar.zza) && this.zzb == zzekdVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Long.hashCode(this.zzb);
    }

    public final String toString() {
        long j = this.zzb;
        int length = String.valueOf(j).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 33 + length + 1);
        sb.append("LogStatement(content=");
        sb.append(str);
        sb.append(", timestamp=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }
}
