package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zav;
import com.oplus.aiunit.vision.lfq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new lfq();
    final int zaa;
    private final ConnectionResult zab;

    @Nullable
    private final zav zac;

    public zak(int i, ConnectionResult connectionResult, @Nullable zav zavVar) {
        this.zaa = i;
        this.zab = connectionResult;
        this.zac = zavVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zaa);
        xoh.F(parcel, 2, this.zab, i, false);
        xoh.F(parcel, 3, this.zac, i, false);
        xoh.b(parcel, iA);
    }

    public final ConnectionResult zaa() {
        return this.zab;
    }

    @Nullable
    public final zav zab() {
        return this.zac;
    }
}
