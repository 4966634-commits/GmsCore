package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ijq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = new ijq();
    private final String accountType;
    private final int zzbw;
    private final int zzv;

    public zzab(String str, int i) {
        this(1, str, i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzv);
        xoh.H(parcel, 2, this.accountType, false);
        xoh.u(parcel, 3, this.zzbw);
        xoh.b(parcel, iA);
    }

    public zzab(int i, String str, int i2) {
        this.zzv = 1;
        this.accountType = (String) ise.l(str);
        this.zzbw = i2;
    }
}
