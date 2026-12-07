package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgab {
    private final String zza;
    private final AppType zzb;

    public zzgab(String packageName, AppType type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = packageName;
        this.zzb = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgab)) {
            return false;
        }
        zzgab zzgabVar = (zzgab) obj;
        return Intrinsics.areEqual(this.zza, zzgabVar.zza) && this.zzb == zzgabVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        AppType appType = this.zzb;
        StringBuilder sb = new StringBuilder(length + 26 + String.valueOf(appType).length() + 1);
        sb.append("AppKey(packageName=");
        sb.append(str);
        sb.append(", type=");
        sb.append(appType);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final AppType zzb() {
        return this.zzb;
    }
}
