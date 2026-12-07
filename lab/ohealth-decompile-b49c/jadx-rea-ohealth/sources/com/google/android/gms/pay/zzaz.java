package com.google.android.gms.pay;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.psq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzaz extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaz> CREATOR = new psq();
    private zzbb zza;

    @Nullable
    private Bitmap zzb;

    private zzaz() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaz) {
            zzaz zzazVar = (zzaz) obj;
            if (icd.a(this.zza, zzazVar.zza) && icd.a(this.zzb, zzazVar.zzb)) {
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
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.b(parcel, iA);
    }

    public zzaz(zzbb zzbbVar, @Nullable Bitmap bitmap) {
        this.zza = zzbbVar;
        this.zzb = bitmap;
    }
}
