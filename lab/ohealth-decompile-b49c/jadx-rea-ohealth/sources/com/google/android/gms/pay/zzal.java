package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.nnq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzal> CREATOR = new nnq();

    @Nullable
    private String zza;

    @Nullable
    private String zzb;

    private zzal() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzal) {
            zzal zzalVar = (zzal) obj;
            if (icd.a(this.zza, zzalVar.zza) && icd.a(this.zzb, zzalVar.zzb)) {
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
        xoh.H(parcel, 1, this.zza, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzal(@Nullable String str, @Nullable String str2) {
        this.zza = str;
        this.zzb = str2;
    }
}
