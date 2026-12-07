package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.bmq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzah> CREATOR = new bmq();
    private final String accountType;
    private final PendingIntent zzbx;
    private final int zzv;

    public zzah(String str, PendingIntent pendingIntent) {
        this(1, str, pendingIntent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzv);
        xoh.H(parcel, 2, this.accountType, false);
        xoh.F(parcel, 3, this.zzbx, i, false);
        xoh.b(parcel, iA);
    }

    public zzah(int i, String str, PendingIntent pendingIntent) {
        this.zzv = 1;
        this.accountType = (String) ise.l(str);
        this.zzbx = (PendingIntent) ise.l(pendingIntent);
    }
}
