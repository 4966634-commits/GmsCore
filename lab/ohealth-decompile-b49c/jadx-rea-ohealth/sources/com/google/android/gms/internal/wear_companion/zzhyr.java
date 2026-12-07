package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import com.google.android.gms.wearable.DataItemAsset;
import com.google.common.base.Optional;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhyr {
    private final int zza;
    private final ComponentName zzb;
    private final Optional zzc;
    private final Optional zzd;
    private final DataItemAsset zze;
    private final String zzf;

    public zzhyr(int i, ComponentName componentName, Optional watchFaceStyle, Optional complicationInfoList, DataItemAsset dataItemAsset, String instanceId) {
        Intrinsics.checkNotNullParameter(watchFaceStyle, "watchFaceStyle");
        Intrinsics.checkNotNullParameter(complicationInfoList, "complicationInfoList");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        this.zza = i;
        this.zzb = componentName;
        this.zzc = watchFaceStyle;
        this.zzd = complicationInfoList;
        this.zze = dataItemAsset;
        this.zzf = instanceId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhyr)) {
            return false;
        }
        zzhyr zzhyrVar = (zzhyr) obj;
        return this.zza == zzhyrVar.zza && Intrinsics.areEqual(this.zzb, zzhyrVar.zzb) && Intrinsics.areEqual(this.zzc, zzhyrVar.zzc) && Intrinsics.areEqual(this.zzd, zzhyrVar.zzd) && Intrinsics.areEqual(this.zze, zzhyrVar.zze) && Intrinsics.areEqual(this.zzf, zzhyrVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.zza) * 31;
        ComponentName componentName = this.zzb;
        int iHashCode2 = (((((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31;
        DataItemAsset dataItemAsset = this.zze;
        return ((iHashCode2 + (dataItemAsset != null ? dataItemAsset.hashCode() : 0)) * 31) + this.zzf.hashCode();
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        ComponentName componentName = this.zzb;
        int length2 = String.valueOf(componentName).length();
        Optional optional = this.zzc;
        int length3 = String.valueOf(optional).length();
        Optional optional2 = this.zzd;
        int length4 = String.valueOf(optional2).length();
        DataItemAsset dataItemAsset = this.zze;
        int length5 = String.valueOf(dataItemAsset).length();
        String str = this.zzf;
        StringBuilder sb = new StringBuilder(length + 49 + length2 + 17 + length3 + 23 + length4 + 23 + length5 + 13 + String.valueOf(str).length() + 1);
        sb.append("WatchFaceFavoriteInfo(favoriteId=");
        sb.append(i);
        sb.append(", componentName=");
        sb.append(componentName);
        sb.append(", watchFaceStyle=");
        sb.append(optional);
        sb.append(", complicationInfoList=");
        sb.append(optional2);
        sb.append(", previewDataItemAsset=");
        sb.append(dataItemAsset);
        sb.append(", instanceId=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final ComponentName zzb() {
        return this.zzb;
    }

    public final Optional zzc() {
        return this.zzc;
    }

    public final Optional zzd() {
        return this.zzd;
    }

    public final DataItemAsset zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzf;
    }
}
