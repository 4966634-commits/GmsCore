package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ovq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbn extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbn> CREATOR = new ovq();

    @Nullable
    private zzbp zza;

    @Nullable
    private String zzb;

    private zzbn() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbn) {
            zzbn zzbnVar = (zzbn) obj;
            if (icd.a(this.zza, zzbnVar.zza) && icd.a(this.zzb, zzbnVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zza, i, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzbn(@Nullable zzbp zzbpVar, @Nullable String str) {
        this.zza = zzbpVar;
        this.zzb = str;
    }
}
