package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhyt {
    private final List zza;
    private final List zzb;

    public zzhyt(List watchFaceFlavors, List watchFaceFlavorInfos) {
        Intrinsics.checkNotNullParameter(watchFaceFlavors, "watchFaceFlavors");
        Intrinsics.checkNotNullParameter(watchFaceFlavorInfos, "watchFaceFlavorInfos");
        this.zza = watchFaceFlavors;
        this.zzb = watchFaceFlavorInfos;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhyt)) {
            return false;
        }
        zzhyt zzhytVar = (zzhyt) obj;
        return Intrinsics.areEqual(this.zza, zzhytVar.zza) && Intrinsics.areEqual(this.zzb, zzhytVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        int length = String.valueOf(list).length();
        List list2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 63 + String.valueOf(list2).length() + 1);
        sb.append("WatchFaceFlavorWrapper(watchFaceFlavors=");
        sb.append(list);
        sb.append(", watchFaceFlavorInfos=");
        sb.append(list2);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
