package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhys {
    private final String zza;
    private final ComponentName zzb;
    private final Function1 zzc;
    private final zzbaq zzd;
    private final List zze;

    public zzhys(String id, ComponentName componentName, Function1 bitmapProvider, zzbaq zzbaqVar, List list) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(bitmapProvider, "bitmapProvider");
        this.zza = id;
        this.zzb = componentName;
        this.zzc = bitmapProvider;
        this.zzd = zzbaqVar;
        this.zze = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhys)) {
            return false;
        }
        zzhys zzhysVar = (zzhys) obj;
        return Intrinsics.areEqual(this.zza, zzhysVar.zza) && Intrinsics.areEqual(this.zzb, zzhysVar.zzb) && Intrinsics.areEqual(this.zzc, zzhysVar.zzc) && Intrinsics.areEqual(this.zzd, zzhysVar.zzd) && Intrinsics.areEqual(this.zze, zzhysVar.zze);
    }

    public final int hashCode() {
        int iHashCode = (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
        zzbaq zzbaqVar = this.zzd;
        int iHashCode2 = ((iHashCode * 31) + (zzbaqVar == null ? 0 : zzbaqVar.hashCode())) * 31;
        List list = this.zze;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        ComponentName componentName = this.zzb;
        int length2 = componentName.toString().length();
        Function1 function1 = this.zzc;
        int length3 = function1.toString().length();
        zzbaq zzbaqVar = this.zzd;
        int length4 = String.valueOf(zzbaqVar).length();
        List list = this.zze;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 17 + length3 + 8 + length4 + 19 + String.valueOf(list).length() + 1);
        sb.append("WatchFaceFlavorInfo(id=");
        sb.append(str);
        sb.append(", componentName=");
        sb.append(componentName);
        sb.append(", bitmapProvider=");
        sb.append(function1);
        sb.append(", style=");
        sb.append(zzbaqVar);
        sb.append(", complicationInfo=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final ComponentName zzb() {
        return this.zzb;
    }

    public final Function1 zzc() {
        return this.zzc;
    }

    public final zzbaq zzd() {
        return this.zzd;
    }

    public final List zze() {
        return this.zze;
    }
}
