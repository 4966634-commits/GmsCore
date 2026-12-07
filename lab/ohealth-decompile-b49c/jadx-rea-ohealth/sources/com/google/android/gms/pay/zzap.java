package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.moq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzap extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzap> CREATOR = new moq();

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private zzc zzd;

    private zzap() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzap) {
            zzap zzapVar = (zzap) obj;
            if (icd.a(this.zza, zzapVar.zza) && icd.a(this.zzb, zzapVar.zzb) && icd.a(this.zzc, zzapVar.zzc) && icd.a(this.zzd, zzapVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.F(parcel, 4, this.zzd, i, false);
        xoh.b(parcel, iA);
    }

    public zzap(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable zzc zzcVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzcVar;
    }
}
