package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzccg {
    public static final zzccf zza = new zzccf(null);
    private final Date zzb;
    private final Date zzc;

    public /* synthetic */ zzccg(Date date, Date date2, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzb = date;
        this.zzc = date2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzccg)) {
            return false;
        }
        zzccg zzccgVar = (zzccg) obj;
        return Intrinsics.areEqual(this.zzb, zzccgVar.zzb) && Intrinsics.areEqual(this.zzc, zzccgVar.zzc);
    }

    public final int hashCode() {
        return (this.zzb.hashCode() * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        Date date = this.zzb;
        int length = String.valueOf(date).length();
        Date date2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 14 + String.valueOf(date2).length() + 1);
        sb.append("EventWindow{");
        sb.append(date);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(date2);
        sb.append("}");
        return sb.toString();
    }

    public final Date zza() {
        return this.zzb;
    }

    public final Date zzb() {
        return this.zzc;
    }
}
