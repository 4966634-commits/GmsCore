package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.q6t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzyd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzyd> CREATOR = new q6t();
    private final int zza;
    private final boolean zzb;

    public zzyd(int i, boolean z) {
        this.zza = i;
        this.zzb = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.g(parcel, 2, this.zzb);
        xoh.b(parcel, iA);
    }
}
