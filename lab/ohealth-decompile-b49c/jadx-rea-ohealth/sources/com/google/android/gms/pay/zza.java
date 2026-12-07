package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.orq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zza extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zza> CREATOR = new orq();

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    @Nullable
    private String zzc;

    private zza() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zza) {
            zza zzaVar = (zza) obj;
            if (icd.a(this.zza, zzaVar.zza) && icd.a(this.zzb, zzaVar.zzb) && icd.a(this.zzc, zzaVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.b(parcel, iA);
    }

    public zza(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }
}
