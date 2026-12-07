package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.u0r;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzch extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzch> CREATOR = new u0r();
    private int zza;
    private boolean zzb;

    @Nullable
    private String zzc;

    @Nullable
    private String zzd;

    @Nullable
    private zzbz zze;

    @Nullable
    private zzap zzf;

    private zzch() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzch) {
            zzch zzchVar = (zzch) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzchVar.zza)) && icd.a(Boolean.valueOf(this.zzb), Boolean.valueOf(zzchVar.zzb)) && icd.a(this.zzc, zzchVar.zzc) && icd.a(this.zzd, zzchVar.zzd) && icd.a(this.zze, zzchVar.zze) && icd.a(this.zzf, zzchVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), Boolean.valueOf(this.zzb), this.zzc, this.zzd, this.zze, this.zzf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.g(parcel, 2, this.zzb);
        xoh.H(parcel, 3, this.zzc, false);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.F(parcel, 5, this.zze, i, false);
        xoh.F(parcel, 6, this.zzf, i, false);
        xoh.b(parcel, iA);
    }

    public zzch(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable zzbz zzbzVar, @Nullable zzap zzapVar) {
        this.zza = i;
        this.zzb = z;
        this.zzc = str;
        this.zzd = str2;
        this.zze = zzbzVar;
        this.zzf = zzapVar;
    }
}
