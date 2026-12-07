package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
final class zzebs {
    private final long zza;
    private final List zzb;
    private final int zzc;
    private final boolean zzd;

    public /* synthetic */ zzebs(long j, List sessionState, int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        this.zza = j;
        this.zzb = sessionState;
        this.zzc = i;
        this.zzd = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzebs)) {
            return false;
        }
        zzebs zzebsVar = (zzebs) obj;
        return Duration.m6218equalsimpl0(this.zza, zzebsVar.zza) && Intrinsics.areEqual(this.zzb, zzebsVar.zzb) && this.zzc == zzebsVar.zzc && this.zzd == zzebsVar.zzd;
    }

    public final int hashCode() {
        return (((((Duration.m6234hashCodeimpl(this.zza) * 31) + this.zzb.hashCode()) * 31) + Integer.hashCode(this.zzc)) * 31) + Boolean.hashCode(this.zzd);
    }

    public final String toString() {
        String strM6253toStringimpl = Duration.m6253toStringimpl(this.zza);
        int length = String.valueOf(strM6253toStringimpl).length();
        List list = this.zzb;
        int length2 = String.valueOf(list).length();
        int i = this.zzc;
        int length3 = String.valueOf(i).length();
        boolean z = this.zzd;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 9 + length3 + 21 + String.valueOf(z).length() + 1);
        sb.append("StateSnapshot(time=");
        sb.append(strM6253toStringimpl);
        sb.append(", sessionState=");
        sb.append(list);
        sb.append(", tokens=");
        sb.append(i);
        sb.append(", subscriptionUsable=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }
}
