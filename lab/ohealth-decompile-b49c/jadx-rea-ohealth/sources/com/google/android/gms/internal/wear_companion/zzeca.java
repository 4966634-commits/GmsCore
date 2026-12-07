package com.google.android.gms.internal.wear_companion;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzeca {
    private final Set zza;
    private final zzehw zzb;

    public zzeca(Set matchingSubscriptions, zzehw zzehwVar) {
        Intrinsics.checkNotNullParameter(matchingSubscriptions, "matchingSubscriptions");
        this.zza = matchingSubscriptions;
        this.zzb = zzehwVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeca)) {
            return false;
        }
        zzeca zzecaVar = (zzeca) obj;
        return Intrinsics.areEqual(this.zza, zzecaVar.zza) && Intrinsics.areEqual(this.zzb, zzecaVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        zzehw zzehwVar = this.zzb;
        return iHashCode + (zzehwVar == null ? 0 : zzehwVar.hashCode());
    }

    public final String toString() {
        Set set = this.zza;
        int length = String.valueOf(set).length();
        zzehw zzehwVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 51 + String.valueOf(zzehwVar).length() + 1);
        sb.append("SelectedSessionState(matchingSubscriptions=");
        sb.append(set);
        sb.append(", state=");
        sb.append(zzehwVar);
        sb.append(")");
        return sb.toString();
    }

    public final Set zza() {
        return this.zza;
    }

    public final zzehw zzb() {
        return this.zzb;
    }

    public final boolean zzc(zzzm subscription) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        return this.zza.contains(subscription);
    }
}
