package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzilz {
    private final String zza;
    private final List zzb;

    public zzilz(String content, List files) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(files, "files");
        this.zza = content;
        this.zzb = files;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzilz)) {
            return false;
        }
        zzilz zzilzVar = (zzilz) obj;
        return Intrinsics.areEqual(this.zza, zzilzVar.zza) && Intrinsics.areEqual(this.zzb, zzilzVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        List list = this.zzb;
        int length = String.valueOf(list).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 30 + length + 1);
        sb.append("SystemLicense(content=");
        sb.append(str);
        sb.append(", files=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
