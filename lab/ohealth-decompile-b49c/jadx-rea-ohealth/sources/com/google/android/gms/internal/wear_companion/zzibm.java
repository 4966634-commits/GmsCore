package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzibm extends zzibn {
    private final zzbaq zza;
    private final List zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzibm(zzbaq watchFaceStyle, List complicationInfo) {
        super(null);
        Intrinsics.checkNotNullParameter(watchFaceStyle, "watchFaceStyle");
        Intrinsics.checkNotNullParameter(complicationInfo, "complicationInfo");
        this.zza = watchFaceStyle;
        this.zzb = complicationInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzibm)) {
            return false;
        }
        zzibm zzibmVar = (zzibm) obj;
        return Intrinsics.areEqual(this.zza, zzibmVar.zza) && Intrinsics.areEqual(this.zzb, zzibmVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzbaq zzbaqVar = this.zza;
        int length = String.valueOf(zzbaqVar).length();
        List list = this.zzb;
        StringBuilder sb = new StringBuilder(length + 42 + String.valueOf(list).length() + 1);
        sb.append("Success(watchFaceStyle=");
        sb.append(zzbaqVar);
        sb.append(", complicationInfo=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final zzbaq zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
