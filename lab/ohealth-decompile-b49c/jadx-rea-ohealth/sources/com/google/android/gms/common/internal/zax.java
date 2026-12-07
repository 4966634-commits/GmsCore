package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.mgq;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new mgq();
    final int zaa;
    private final int zab;
    private final int zac;

    @Nullable
    @Deprecated
    private final Scope[] zad;

    public zax(int i, int i2, int i3, @Nullable Scope[] scopeArr) {
        this.zaa = i;
        this.zab = i2;
        this.zac = i3;
        this.zad = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zaa;
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, i2);
        xoh.u(parcel, 2, this.zab);
        xoh.u(parcel, 3, this.zac);
        xoh.K(parcel, 4, this.zad, i, false);
        xoh.b(parcel, iA);
    }
}
