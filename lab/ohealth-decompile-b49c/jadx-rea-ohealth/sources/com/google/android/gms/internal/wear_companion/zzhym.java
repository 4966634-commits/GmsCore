package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import com.google.android.libraries.wear.companion.watchfaces.DefaultWatchFaceInfo;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhym extends zzhyn {
    private final Map zza;
    private final List zzb;
    private final Map zzc;
    private final List zzd;
    private final ComponentName zze;
    private final Integer zzf;
    private final DefaultWatchFaceInfo zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhym(Map watchFaces, List watchFaceFlavors, Map watchFaceFavorites, List orderedFavoritesId, ComponentName componentName, Integer num, DefaultWatchFaceInfo defaultWatchFaceInfo) {
        super(null);
        Intrinsics.checkNotNullParameter(watchFaces, "watchFaces");
        Intrinsics.checkNotNullParameter(watchFaceFlavors, "watchFaceFlavors");
        Intrinsics.checkNotNullParameter(watchFaceFavorites, "watchFaceFavorites");
        Intrinsics.checkNotNullParameter(orderedFavoritesId, "orderedFavoritesId");
        this.zza = watchFaces;
        this.zzb = watchFaceFlavors;
        this.zzc = watchFaceFavorites;
        this.zzd = orderedFavoritesId;
        this.zze = componentName;
        this.zzf = num;
        this.zzg = defaultWatchFaceInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhym)) {
            return false;
        }
        zzhym zzhymVar = (zzhym) obj;
        return Intrinsics.areEqual(this.zza, zzhymVar.zza) && Intrinsics.areEqual(this.zzb, zzhymVar.zzb) && Intrinsics.areEqual(this.zzc, zzhymVar.zzc) && Intrinsics.areEqual(this.zzd, zzhymVar.zzd) && Intrinsics.areEqual(this.zze, zzhymVar.zze) && Intrinsics.areEqual(this.zzf, zzhymVar.zzf) && Intrinsics.areEqual(this.zzg, zzhymVar.zzg);
    }

    public final int hashCode() {
        int iHashCode = (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
        ComponentName componentName = this.zze;
        int iHashCode2 = ((iHashCode * 31) + (componentName == null ? 0 : componentName.hashCode())) * 31;
        Integer num = this.zzf;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        DefaultWatchFaceInfo defaultWatchFaceInfo = this.zzg;
        return iHashCode3 + (defaultWatchFaceInfo != null ? defaultWatchFaceInfo.hashCode() : 0);
    }

    public final String toString() {
        Map map = this.zza;
        int length = String.valueOf(map).length();
        List list = this.zzb;
        int length2 = String.valueOf(list).length();
        Map map2 = this.zzc;
        int length3 = String.valueOf(map2).length();
        List list2 = this.zzd;
        int length4 = String.valueOf(list2).length();
        ComponentName componentName = this.zze;
        int length5 = String.valueOf(componentName).length();
        Integer num = this.zzf;
        int length6 = String.valueOf(num).length();
        DefaultWatchFaceInfo defaultWatchFaceInfo = this.zzg;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 21 + length3 + 21 + length4 + 28 + length5 + 20 + length6 + 19 + String.valueOf(defaultWatchFaceInfo).length() + 1);
        sb.append("SuccessResult(watchFaces=");
        sb.append(map);
        sb.append(", watchFaceFlavors=");
        sb.append(list);
        sb.append(", watchFaceFavorites=");
        sb.append(map2);
        sb.append(", orderedFavoritesId=");
        sb.append(list2);
        sb.append(", currentWatchFaceComponent=");
        sb.append(componentName);
        sb.append(", currentFavoriteId=");
        sb.append(num);
        sb.append(", defaultWatchface=");
        sb.append(defaultWatchFaceInfo);
        sb.append(")");
        return sb.toString();
    }

    public final Map zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    public final Map zzc() {
        return this.zzc;
    }

    public final List zzd() {
        return this.zzd;
    }

    public final ComponentName zze() {
        return this.zze;
    }

    public final Integer zzf() {
        return this.zzf;
    }

    public final DefaultWatchFaceInfo zzg() {
        return this.zzg;
    }
}
