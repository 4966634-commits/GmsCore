package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzidv {
    private final String zza;
    private final String zzb;
    private final Drawable zzc;
    private final List zzd;
    private final List zze;
    private final List zzf;

    public zzidv(String componentName, String name, Drawable drawable, List supportedTypes, List safeWatchFaceSupportedTypes, List safeWatchFaces) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        Intrinsics.checkNotNullParameter(safeWatchFaceSupportedTypes, "safeWatchFaceSupportedTypes");
        Intrinsics.checkNotNullParameter(safeWatchFaces, "safeWatchFaces");
        this.zza = componentName;
        this.zzb = name;
        this.zzc = drawable;
        this.zzd = supportedTypes;
        this.zze = safeWatchFaceSupportedTypes;
        this.zzf = safeWatchFaces;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidv)) {
            return false;
        }
        zzidv zzidvVar = (zzidv) obj;
        return Intrinsics.areEqual(this.zza, zzidvVar.zza) && Intrinsics.areEqual(this.zzb, zzidvVar.zzb) && Intrinsics.areEqual(this.zzc, zzidvVar.zzc) && Intrinsics.areEqual(this.zzd, zzidvVar.zzd) && Intrinsics.areEqual(this.zze, zzidvVar.zze) && Intrinsics.areEqual(this.zzf, zzidvVar.zzf);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (((((((iHashCode * 31) + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        Drawable drawable = this.zzc;
        int length3 = String.valueOf(drawable).length();
        List list = this.zzd;
        int length4 = String.valueOf(list).length();
        List list2 = this.zze;
        int length5 = String.valueOf(list2).length();
        List list3 = this.zzf;
        StringBuilder sb = new StringBuilder(length + 49 + length2 + 7 + length3 + 17 + length4 + 30 + length5 + 17 + list3.toString().length() + 1);
        sb.append("ChannelComplicationProvider(componentName=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(drawable);
        sb.append(", supportedTypes=");
        sb.append(list);
        sb.append(", safeWatchFaceSupportedTypes=");
        sb.append(list2);
        sb.append(", safeWatchFaces=");
        sb.append(list3);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final Drawable zzc() {
        return this.zzc;
    }

    public final List zzd(ComponentName watchFace) {
        Intrinsics.checkNotNullParameter(watchFace, "watchFace");
        if (!Intrinsics.areEqual(watchFace.getClassName(), "_placeholder_")) {
            List list = this.zzf;
            if (!list.contains(watchFace.flattenToString()) && !list.contains(watchFace.getPackageName())) {
                String str = zzidx.zza;
                if (Log.isLoggable(str, 3)) {
                    List list2 = this.zzd;
                    new StringBuilder(String.valueOf(list2).length() + 48);
                    Objects.toString(list2);
                    Iterator<String> it = StringsKt.chunked("WF is not restricted/a DWF/safe, supportedTypes=".concat(String.valueOf(list2)), 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                return this.zzd;
            }
        }
        List list3 = this.zze;
        if (list3.isEmpty()) {
            String str2 = zzidx.zza;
            if (Log.isLoggable(str2, 3)) {
                List list4 = this.zzd;
                new StringBuilder(String.valueOf(list4).length() + 53);
                Objects.toString(list4);
                Iterator<String> it2 = StringsKt.chunked("safeWatchFaceSupportedTypes is empty, supportedTypes=".concat(String.valueOf(list4)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
            list3 = this.zzd;
        }
        return list3;
    }
}
