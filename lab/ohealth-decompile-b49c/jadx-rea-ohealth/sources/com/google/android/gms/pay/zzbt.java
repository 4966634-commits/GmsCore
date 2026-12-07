package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.owq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbt> CREATOR = new owq();
    private String zza;
    private long zzb;

    @Nullable
    private String zzc;

    private zzbt() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbt) {
            zzbt zzbtVar = (zzbt) obj;
            if (icd.a(this.zza, zzbtVar.zza) && icd.a(Long.valueOf(this.zzb), Long.valueOf(zzbtVar.zzb)) && icd.a(this.zzc, zzbtVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, Long.valueOf(this.zzb), this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.z(parcel, 2, this.zzb);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.b(parcel, iA);
    }

    public zzbt(String str, long j, @Nullable String str2) {
        this.zza = str;
        this.zzb = j;
        this.zzc = str2;
    }
}
