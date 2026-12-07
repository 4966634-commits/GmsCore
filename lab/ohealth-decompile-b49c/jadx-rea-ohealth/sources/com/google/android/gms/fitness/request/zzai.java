package com.google.android.gms.fitness.request;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fitness.zzem;
import com.google.android.gms.internal.fitness.zzep;
import com.oplus.aiunit.vision.slq;
import com.oplus.aiunit.vision.xoh;

@Deprecated
/* loaded from: classes3.dex */
public final class zzai extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzai> CREATOR = new slq();
    private final zzem zzrn;

    public zzai(IBinder iBinder) {
        this.zzrn = zzep.zzk(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.t(parcel, 1, this.zzrn.asBinder(), false);
        xoh.b(parcel, iA);
    }

    public zzai(zzem zzemVar) {
        this.zzrn = zzemVar;
    }
}
