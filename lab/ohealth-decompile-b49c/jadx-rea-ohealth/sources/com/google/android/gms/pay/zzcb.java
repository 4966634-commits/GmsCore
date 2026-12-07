package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.rzq;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzcb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzcb> CREATOR = new rzq();
    private byte[] zza;
    private long zzb;

    private zzcb() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzcb) {
            zzcb zzcbVar = (zzcb) obj;
            if (Arrays.equals(this.zza, zzcbVar.zza) && icd.a(Long.valueOf(this.zzb), Long.valueOf(zzcbVar.zzb))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(Arrays.hashCode(this.zza)), Long.valueOf(this.zzb));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.l(parcel, 1, this.zza, false);
        xoh.z(parcel, 2, this.zzb);
        xoh.b(parcel, iA);
    }

    public zzcb(byte[] bArr, long j) {
        this.zza = bArr;
        this.zzb = j;
    }
}
