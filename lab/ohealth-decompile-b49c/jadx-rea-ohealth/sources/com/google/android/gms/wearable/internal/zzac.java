package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new zzad();
    public final int zza;

    @Nullable
    public final List zzb;

    @Nullable
    public final zzqm zzc;

    public zzac(int i, @Nullable List list, @Nullable zzqm zzqmVar) {
        this.zza = i;
        this.zzb = list;
        this.zzc = zzqmVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.L(parcel, 2, this.zzb, false);
        xoh.F(parcel, 3, this.zzc, i, false);
        xoh.b(parcel, iA);
    }
}
