package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.xwq;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzbv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbv> CREATOR = new xwq();
    private int zza;
    private zzbt[] zzb;

    private zzbv() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbv) {
            zzbv zzbvVar = (zzbv) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzbvVar.zza)) && Arrays.equals(this.zzb, zzbvVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), Integer.valueOf(Arrays.hashCode(this.zzb)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.K(parcel, 2, this.zzb, i, false);
        xoh.b(parcel, iA);
    }

    public zzbv(int i, zzbt[] zzbtVarArr) {
        this.zza = i;
        this.zzb = zzbtVarArr;
    }
}
