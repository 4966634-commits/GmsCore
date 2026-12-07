package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.gwq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzbr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbr> CREATOR = new gwq();
    private String[] zza;

    private zzbr() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbr) {
            return Arrays.equals(this.zza, ((zzbr) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(Arrays.hashCode(this.zza)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.I(parcel, 1, this.zza, false);
        xoh.b(parcel, iA);
    }

    public zzbr(String[] strArr) {
        this.zza = strArr;
    }
}
