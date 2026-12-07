package com.google.android.gms.internal.wear_companion;

import com.google.common.base.Optional;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibe extends zzibf {
    private final List zza;
    private final List zzb;
    private final Integer zzc;
    private final Optional zzd;
    private final Optional zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibe(List userStyleSettingList, List slots, Integer num, Optional watchFaceStyle, Optional complicationInfoList) {
        super(null);
        Intrinsics.checkNotNullParameter(userStyleSettingList, "userStyleSettingList");
        Intrinsics.checkNotNullParameter(slots, "slots");
        Intrinsics.checkNotNullParameter(watchFaceStyle, "watchFaceStyle");
        Intrinsics.checkNotNullParameter(complicationInfoList, "complicationInfoList");
        this.zza = userStyleSettingList;
        this.zzb = slots;
        this.zzc = num;
        this.zzd = watchFaceStyle;
        this.zze = complicationInfoList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzibe)) {
            return false;
        }
        zzibe zzibeVar = (zzibe) obj;
        return Intrinsics.areEqual(this.zza, zzibeVar.zza) && Intrinsics.areEqual(this.zzb, zzibeVar.zzb) && Intrinsics.areEqual(this.zzc, zzibeVar.zzc) && Intrinsics.areEqual(this.zzd, zzibeVar.zzd) && Intrinsics.areEqual(this.zze, zzibeVar.zze);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + this.zzb.hashCode();
        Integer num = this.zzc;
        return (((((iHashCode * 31) + (num == null ? 0 : num.hashCode())) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        int length = list.toString().length();
        List list2 = this.zzb;
        int length2 = list2.toString().length();
        Integer num = this.zzc;
        int length3 = String.valueOf(num).length();
        Optional optional = this.zzd;
        int length4 = String.valueOf(optional).length();
        Optional optional2 = this.zze;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 24 + length3 + 17 + length4 + 23 + String.valueOf(optional2).length() + 1);
        sb.append("WatchFaceMetadata(userStyleSettingList=");
        sb.append(list);
        sb.append(", slots=");
        sb.append(list2);
        sb.append(", remainingPhotoStorage=");
        sb.append(num);
        sb.append(", watchFaceStyle=");
        sb.append(optional);
        sb.append(", complicationInfoList=");
        sb.append(optional2);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    public final Integer zzc() {
        return this.zzc;
    }

    public final Optional zzd() {
        return this.zzd;
    }

    public final Optional zze() {
        return this.zze;
    }
}
