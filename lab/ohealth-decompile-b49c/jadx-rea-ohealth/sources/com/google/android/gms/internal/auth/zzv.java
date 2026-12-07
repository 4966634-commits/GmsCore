package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.v3t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new v3t();
    private final String accountType;
    private final int zzv;

    public zzv(String str) {
        this(1, str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzv);
        xoh.H(parcel, 2, this.accountType, false);
        xoh.b(parcel, iA);
    }

    public zzv(int i, String str) {
        this.zzv = 1;
        this.accountType = (String) ise.l(str);
    }
}
