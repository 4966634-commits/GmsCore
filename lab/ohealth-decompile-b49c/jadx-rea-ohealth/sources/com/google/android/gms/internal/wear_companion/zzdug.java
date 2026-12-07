package com.google.android.gms.internal.wear_companion;

import androidx.annotation.DrawableRes;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdug {
    private final String zza;
    private final String zzb;
    private final int zzc;

    public zzdug(String action, String name, @DrawableRes int i) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(name, "name");
        this.zza = action;
        this.zzb = name;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdug)) {
            return false;
        }
        zzdug zzdugVar = (zzdug) obj;
        return Intrinsics.areEqual(this.zza, zzdugVar.zza) && Intrinsics.areEqual(this.zzb, zzdugVar.zzb) && this.zzc == zzdugVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + Integer.hashCode(this.zzc);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        int i = this.zzc;
        StringBuilder sb = new StringBuilder(length + 27 + length2 + 7 + String.valueOf(i).length() + 1);
        sb.append("CustomAction(action=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
