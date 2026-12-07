package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.lcq;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zaa extends AbstractSafeParcelable implements p2h {
    public static final Parcelable.Creator<zaa> CREATOR = new lcq();
    final int zaa;
    private int zab;

    @Nullable
    private Intent zac;

    public zaa() {
        this(2, 0, null);
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zab == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zaa;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.u(parcel, 2, this.zab);
        xoh.F(parcel, 3, this.zac, i, false);
        xoh.b(parcel, iA);
    }

    public zaa(int i, int i2, @Nullable Intent intent) {
        this.zaa = i;
        this.zab = i2;
        this.zac = intent;
    }
}
