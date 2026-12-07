package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.fxq;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzbx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbx> CREATOR = new fxq();
    private boolean zza;

    @Nullable
    private byte[] zzb;

    private zzbx() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbx) {
            zzbx zzbxVar = (zzbx) obj;
            if (icd.a(Boolean.valueOf(this.zza), Boolean.valueOf(zzbxVar.zza)) && Arrays.equals(this.zzb, zzbxVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Boolean.valueOf(this.zza), Integer.valueOf(Arrays.hashCode(this.zzb)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.g(parcel, 1, this.zza);
        xoh.l(parcel, 2, this.zzb, false);
        xoh.b(parcel, iA);
    }

    public zzbx(boolean z, @Nullable byte[] bArr) {
        this.zza = z;
        this.zzb = bArr;
    }
}
