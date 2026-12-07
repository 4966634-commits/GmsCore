package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.ogs;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzl extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzl> CREATOR = new ogs();
    private long zza;

    private zzl() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzl) {
            return icd.a(Long.valueOf(this.zza), Long.valueOf(((zzl) obj).zza));
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Long.valueOf(this.zza));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.z(parcel, 1, this.zza);
        xoh.b(parcel, iA);
    }

    public zzl(long j) {
        this.zza = j;
    }
}
