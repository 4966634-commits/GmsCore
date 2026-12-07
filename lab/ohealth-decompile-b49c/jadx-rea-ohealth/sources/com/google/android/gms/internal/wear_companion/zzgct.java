package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.App;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgct {
    private final App zza;
    private final Long zzb;

    public zzgct(App app, Long l) {
        Intrinsics.checkNotNullParameter(app, "app");
        this.zza = app;
        this.zzb = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgct)) {
            return false;
        }
        zzgct zzgctVar = (zzgct) obj;
        return Intrinsics.areEqual(this.zza, zzgctVar.zza) && Intrinsics.areEqual(this.zzb, zzgctVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        Long l = this.zzb;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        App app = this.zza;
        int length = String.valueOf(app).length();
        Long l = this.zzb;
        StringBuilder sb = new StringBuilder(length + 31 + String.valueOf(l).length() + 1);
        sb.append("AppData(app=");
        sb.append(app);
        sb.append(", firstInstallTime=");
        sb.append(l);
        sb.append(")");
        return sb.toString();
    }

    public final App zza() {
        return this.zza;
    }

    public final Long zzb() {
        return this.zzb;
    }
}
