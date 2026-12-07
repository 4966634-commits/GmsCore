package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.q4r;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzc extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzc> CREATOR = new q4r();
    private int zza;
    private String zzb;
    private boolean zzc;

    @Nullable
    private String zzd;

    private zzc() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzc) {
            zzc zzcVar = (zzc) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzcVar.zza)) && icd.a(this.zzb, zzcVar.zzb) && icd.a(Boolean.valueOf(this.zzc), Boolean.valueOf(zzcVar.zzc)) && icd.a(this.zzd, zzcVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, Boolean.valueOf(this.zzc), this.zzd);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.g(parcel, 3, this.zzc);
        xoh.H(parcel, 4, this.zzd, false);
        xoh.b(parcel, iA);
    }

    public zzc(int i, String str, boolean z, @Nullable String str2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = z;
        this.zzd = str2;
    }
}
