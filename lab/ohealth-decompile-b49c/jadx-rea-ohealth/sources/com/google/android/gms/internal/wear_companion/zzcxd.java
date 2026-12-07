package com.google.android.gms.internal.wear_companion;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcxd {
    private final String zza;
    private final zziv zzb;
    private final Map zzc;

    public zzcxd(String path, zziv contact, Map assets) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.zza = path;
        this.zzb = contact;
        this.zzc = assets;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcxd)) {
            return false;
        }
        zzcxd zzcxdVar = (zzcxd) obj;
        return Intrinsics.areEqual(this.zza, zzcxdVar.zza) && Intrinsics.areEqual(this.zzb, zzcxdVar.zzb) && Intrinsics.areEqual(this.zzc, zzcxdVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zziv zzivVar = this.zzb;
        int length2 = String.valueOf(zzivVar).length();
        Map map = this.zzc;
        StringBuilder sb = new StringBuilder(length + 31 + length2 + 9 + String.valueOf(map).length() + 1);
        sb.append("ContactDataItem(path=");
        sb.append(str);
        sb.append(", contact=");
        sb.append(zzivVar);
        sb.append(", assets=");
        sb.append(map);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zziv zzb() {
        return this.zzb;
    }

    public final Map zzc() {
        return this.zzc;
    }
}
