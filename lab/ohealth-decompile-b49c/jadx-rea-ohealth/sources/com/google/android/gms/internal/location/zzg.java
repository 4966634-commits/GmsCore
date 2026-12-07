package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.jrr;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzg extends AbstractSafeParcelable implements p2h {
    private final Status zzb;
    public static final zzg zza = new zzg(Status.RESULT_SUCCESS);
    public static final Parcelable.Creator<zzg> CREATOR = new jrr();

    public zzg(Status status) {
        this.zzb = status;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zzb;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.F(parcel, 1, this.zzb, i, false);
        xoh.b(parcel, iA);
    }
}
