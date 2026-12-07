package com.google.android.gms.internal.wear_companion;

import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzbgh {
    private final String zza;
    private final String zzb;

    public zzbgh(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbgh)) {
            return false;
        }
        String str = this.zza;
        return ((str != null && str.equals(((zzbgh) obj).zza)) || (str == null && ((zzbgh) obj).zza == null)) && this.zzb.equals(((zzbgh) obj).zzb);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
