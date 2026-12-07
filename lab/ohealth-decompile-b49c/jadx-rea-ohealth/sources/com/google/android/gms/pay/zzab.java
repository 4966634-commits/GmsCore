package com.google.android.gms.pay;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.icd;
import com.oplus.aiunit.vision.pjq;
import com.oplus.aiunit.vision.xoh;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = new pjq();
    private int zza;

    @Nullable
    private PendingIntent zzb;
    private byte[][] zzc;

    private zzab() {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzab) {
            zzab zzabVar = (zzab) obj;
            if (icd.a(Integer.valueOf(this.zza), Integer.valueOf(zzabVar.zza)) && icd.a(this.zzb, zzabVar.zzb) && Arrays.equals(this.zzc, zzabVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return icd.b(Integer.valueOf(this.zza), this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zza);
        xoh.F(parcel, 2, this.zzb, i, false);
        xoh.m(parcel, 4, this.zzc, false);
        xoh.b(parcel, iA);
    }

    public zzab(int i, @Nullable PendingIntent pendingIntent, byte[][] bArr) {
        this.zza = i;
        this.zzb = pendingIntent;
        this.zzc = bArr;
    }
}
