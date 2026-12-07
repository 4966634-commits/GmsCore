package com.google.android.gms.internal.wear_companion;

import android.graphics.Rect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzidy {
    private final int zza;
    private final Rect zzb;
    private final List zzc;
    private final boolean zzd;
    private final boolean zze;

    public zzidy(int i, Rect rect, List supportedTypes, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(supportedTypes, "supportedTypes");
        this.zza = i;
        this.zzb = rect;
        this.zzc = supportedTypes;
        this.zzd = z;
        this.zze = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzidy)) {
            return false;
        }
        zzidy zzidyVar = (zzidy) obj;
        return this.zza == zzidyVar.zza && Intrinsics.areEqual(this.zzb, zzidyVar.zzb) && Intrinsics.areEqual(this.zzc, zzidyVar.zzc) && this.zzd == zzidyVar.zzd && this.zze == zzidyVar.zze;
    }

    public final int hashCode() {
        return (((((((Integer.hashCode(this.zza) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd)) * 31) + Boolean.hashCode(this.zze);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        Rect rect = this.zzb;
        int length2 = rect.toString().length();
        List list = this.zzc;
        int length3 = list.toString().length();
        boolean z = this.zzd;
        int length4 = String.valueOf(z).length();
        boolean z2 = this.zze;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 17 + length3 + 21 + length4 + 23 + String.valueOf(z2).length() + 1);
        sb.append("ChannelComplicationSlot(slotId=");
        sb.append(i);
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", supportedTypes=");
        sb.append(list);
        sb.append(", isInitiallyEnabled=");
        sb.append(z);
        sb.append(", hasFixedComplication=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final Rect zzb() {
        return this.zzb;
    }

    public final List zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final boolean zze() {
        return this.zze;
    }
}
