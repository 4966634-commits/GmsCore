package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.atq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = new atq();
    private int zza;
    private String zzb;

    private zzbb() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbb) {
            zzbb zzbbVar = (zzbb) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzbbVar.zza)) && icd.a(this.zzb, zzbbVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzbb(int i, String str) {
        this.zza = i;
        this.zzb = str;
    }
}
