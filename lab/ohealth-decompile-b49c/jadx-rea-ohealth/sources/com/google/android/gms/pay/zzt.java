package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.b1t;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new b1t();
    private zzaz[] zza;

    private zzt() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzt) {
            return Arrays.equals(this.zza, ((zzt) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(Arrays.hashCode(this.zza)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.K(parcel, 2, this.zza, i, false);
        xoh.b(parcel, iA);
    }

    public zzt(zzaz[] zzazVarArr) {
        this.zza = zzazVarArr;
    }
}
