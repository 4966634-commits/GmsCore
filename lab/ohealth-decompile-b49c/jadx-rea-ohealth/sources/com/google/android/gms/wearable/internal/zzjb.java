package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.xoh;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzjb> CREATOR = new zzjc();
    public final int zza;
    public final List zzb;

    public zzjb(int i, List list) {
        this.zza = i;
        this.zzb = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, i2);
        xoh.L(parcel, 3, this.zzb, false);
        xoh.b(parcel, iA);
    }
}
