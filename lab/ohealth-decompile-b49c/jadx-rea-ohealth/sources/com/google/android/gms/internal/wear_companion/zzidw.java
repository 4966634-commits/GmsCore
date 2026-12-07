package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidw {
    private final String zza;
    private final String zzb;
    private final Drawable zzc;
    private final List zzd;

    public zzidw(String packageName, String name, Drawable drawable, List providers) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.zza = packageName;
        this.zzb = name;
        this.zzc = drawable;
        this.zzd = providers;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidw)) {
            return false;
        }
        zzidw zzidwVar = (zzidw) obj;
        return Intrinsics.areEqual(this.zza, zzidwVar.zza) && Intrinsics.areEqual(this.zzb, zzidwVar.zzb) && Intrinsics.areEqual(this.zzc, zzidwVar.zzc) && Intrinsics.areEqual(this.zzd, zzidwVar.zzd);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (((iHashCode * 31) + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        Drawable drawable = this.zzc;
        int length3 = String.valueOf(drawable).length();
        List list = this.zzd;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 7 + length3 + 12 + String.valueOf(list).length() + 1);
        sb.append("ChannelComplicationProviderApp(packageName=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", providers=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final Drawable zzc() {
        return this.zzc;
    }

    public final List zzd() {
        return this.zzd;
    }
}
