package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.wuq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzas extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzas> CREATOR = new wuq();
    private final double zza;
    private final double zzb;

    public zzas(double d, double d2) {
        this.zza = d;
        this.zzb = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        double d = this.zza;
        int iA = xoh.a(parcel);
        xoh.n(parcel, 1, d);
        xoh.n(parcel, 2, this.zzb);
        xoh.b(parcel, iA);
    }
}
