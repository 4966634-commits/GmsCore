package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
final class zzebr {
    private final long zza;
    private final int zzb;
    private final int zzc;

    public /* synthetic */ zzebr(long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = j;
        this.zzb = i;
        this.zzc = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzebr)) {
            return false;
        }
        zzebr zzebrVar = (zzebr) obj;
        return Duration.m6218equalsimpl0(this.zza, zzebrVar.zza) && this.zzb == zzebrVar.zzb && this.zzc == zzebrVar.zzc;
    }

    public final int hashCode() {
        return (((Duration.m6234hashCodeimpl(this.zza) * 31) + Integer.hashCode(this.zzb)) * 31) + Integer.hashCode(this.zzc);
    }

    public final String toString() {
        String strM6253toStringimpl = Duration.m6253toStringimpl(this.zza);
        int length = String.valueOf(strM6253toStringimpl).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        int i2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 58 + length2 + 27 + String.valueOf(i2).length() + 1);
        sb.append("ParsedRateLimitingParameters(refillPeriod=");
        sb.append(strM6253toStringimpl);
        sb.append(", tokenCapacity=");
        sb.append(i);
        sb.append(", tokenReenablingThreshold=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
