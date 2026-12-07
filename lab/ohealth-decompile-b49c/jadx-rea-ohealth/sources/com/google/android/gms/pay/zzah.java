package com.google.android.gms.pay;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.xoh;
import com.oplus.aiunit.vision.zlq;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new zlq();
    private zzcd[] zza;
    private Bitmap zzb;
    private Bitmap zzc;
    private zzch[] zzd;

    private zzah() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzah) {
            zzah zzahVar = (zzah) obj;
            if (Arrays.equals(this.zza, zzahVar.zza) && icd.a(this.zzb, zzahVar.zzb) && icd.a(this.zzc, zzahVar.zzc) && Arrays.equals(this.zzd, zzahVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(Arrays.hashCode(this.zza)), this.zzb, this.zzc, Integer.valueOf(Arrays.hashCode(this.zzd)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.K(parcel, 1, this.zza, i, false);
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.K(parcel, 4, this.zzd, i, false);
        xoh.b(parcel, iA);
    }

    public zzah(zzcd[] zzcdVarArr, Bitmap bitmap, Bitmap bitmap2, zzch[] zzchVarArr) {
        this.zza = zzcdVarArr;
        this.zzb = bitmap;
        this.zzc = bitmap2;
        this.zzd = zzchVarArr;
    }
}
