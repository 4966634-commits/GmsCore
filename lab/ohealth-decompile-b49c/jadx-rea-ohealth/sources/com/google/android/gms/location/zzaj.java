package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bnq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new bnq();
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;

    public zzaj(int i, int i2, int i3, int i4) {
        ise.s(i >= 0 && i <= 23, "Start hour must be in range [0, 23].");
        ise.s(i2 >= 0 && i2 <= 59, "Start minute must be in range [0, 59].");
        ise.s(i3 >= 0 && i3 <= 23, "End hour must be in range [0, 23].");
        ise.s(i4 >= 0 && i4 <= 59, "End minute must be in range [0, 59].");
        ise.s(((i + i2) + i3) + i4 > 0, "Parameters can't be all 0.");
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = i4;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaj)) {
            return false;
        }
        zzaj zzajVar = (zzaj) obj;
        return this.zza == zzajVar.zza && this.zzb == zzajVar.zzb && this.zzc == zzajVar.zzc && this.zzd == zzajVar.zzd;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd));
    }

    public final String toString() {
        return "UserPreferredSleepWindow [startHour=" + this.zza + ", startMinute=" + this.zzb + ", endHour=" + this.zzc + ", endMinute=" + this.zzd + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        ise.l(parcel);
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.u(parcel, 2, this.zzb);
        xoh.u(parcel, 3, this.zzc);
        xoh.u(parcel, 4, this.zzd);
        xoh.b(parcel, iA);
    }
}
