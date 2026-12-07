package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.calendar.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzcct {
    private final Calendar zza;
    private final zzccs zzb;
    private final zzbpe zzc;

    public zzcct(Calendar calendar, zzccs action, zzbpe resultStream) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(resultStream, "resultStream");
        this.zza = calendar;
        this.zzb = action;
        this.zzc = resultStream;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcct)) {
            return false;
        }
        zzcct zzcctVar = (zzcct) obj;
        return Intrinsics.areEqual(this.zza, zzcctVar.zza) && this.zzb == zzcctVar.zzb && Intrinsics.areEqual(this.zzc, zzcctVar.zzc);
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        Calendar calendar = this.zza;
        int length = String.valueOf(calendar).length();
        zzccs zzccsVar = this.zzb;
        int length2 = String.valueOf(zzccsVar).length();
        zzbpe zzbpeVar = this.zzc;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 15 + zzbpeVar.toString().length() + 1);
        sb.append("CalendarMessage(calendar=");
        sb.append(calendar);
        sb.append(", action=");
        sb.append(zzccsVar);
        sb.append(", resultStream=");
        sb.append(zzbpeVar);
        sb.append(")");
        return sb.toString();
    }

    public final Calendar zza() {
        return this.zza;
    }

    public final zzccs zzb() {
        return this.zzb;
    }

    public final zzbpe zzc() {
        return this.zzc;
    }
}
