package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeau {
    private final List zza;
    private final List zzb;
    private final String zzc;

    public zzeau(List nonAdaptiveBridgingEnabledWatches, List adaptiveBridgingEnabledWatches, String debugInformation) {
        Intrinsics.checkNotNullParameter(nonAdaptiveBridgingEnabledWatches, "nonAdaptiveBridgingEnabledWatches");
        Intrinsics.checkNotNullParameter(adaptiveBridgingEnabledWatches, "adaptiveBridgingEnabledWatches");
        Intrinsics.checkNotNullParameter(debugInformation, "debugInformation");
        this.zza = nonAdaptiveBridgingEnabledWatches;
        this.zzb = adaptiveBridgingEnabledWatches;
        this.zzc = debugInformation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeau)) {
            return false;
        }
        zzeau zzeauVar = (zzeau) obj;
        return Intrinsics.areEqual(this.zza, zzeauVar.zza) && Intrinsics.areEqual(this.zzb, zzeauVar.zzb) && Intrinsics.areEqual(this.zzc, zzeauVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        int length = String.valueOf(list).length();
        List list2 = this.zzb;
        int length2 = length + 84 + String.valueOf(list2).length();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(length2 + 19 + str.length() + 1);
        sb.append("SyncEnabledState(nonAdaptiveBridgingEnabledWatches=");
        sb.append(list);
        sb.append(", adaptiveBridgingEnabledWatches=");
        sb.append(list2);
        sb.append(", debugInformation=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }
}
