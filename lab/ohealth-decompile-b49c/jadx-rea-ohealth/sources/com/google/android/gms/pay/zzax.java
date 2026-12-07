package com.google.android.gms.pay;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.sqq;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzax> CREATOR = new sqq();
    private String zza;
    private String zzb;
    private boolean zzc;

    @Nullable
    private byte[] zzd;
    private int zze;

    private zzax() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzax) {
            zzax zzaxVar = (zzax) obj;
            if (icd.a(this.zza, zzaxVar.zza) && icd.a(this.zzb, zzaxVar.zzb) && icd.a(Boolean.valueOf(this.zzc), Boolean.valueOf(zzaxVar.zzc)) && Arrays.equals(this.zzd, zzaxVar.zzd) && icd.a(Integer.valueOf(this.zze), Integer.valueOf(zzaxVar.zze))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(this.zza, this.zzb, Boolean.valueOf(this.zzc), Integer.valueOf(Arrays.hashCode(this.zzd)), Integer.valueOf(this.zze));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.H(parcel, 1, this.zza, false);
        xoh.H(parcel, 2, this.zzb, false);
        xoh.g(parcel, 3, this.zzc);
        xoh.l(parcel, 4, this.zzd, false);
        xoh.u(parcel, 5, this.zze);
        xoh.b(parcel, iA);
    }

    public zzax(String str, String str2, boolean z, @Nullable byte[] bArr, int i) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = bArr;
        this.zze = i;
    }
}
