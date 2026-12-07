package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.ilq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzaf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaf> CREATOR = new ilq();
    private final String accountType;
    private final byte[] zzbp;
    private final int zzv;

    public zzaf(String str, byte[] bArr) {
        this(1, str, bArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzv);
        xoh.H(parcel, 2, this.accountType, false);
        xoh.l(parcel, 3, this.zzbp, false);
        xoh.b(parcel, iA);
    }

    public zzaf(int i, String str, byte[] bArr) {
        this.zzv = 1;
        this.accountType = (String) ise.l(str);
        this.zzbp = (byte[]) ise.l(bArr);
    }
}
