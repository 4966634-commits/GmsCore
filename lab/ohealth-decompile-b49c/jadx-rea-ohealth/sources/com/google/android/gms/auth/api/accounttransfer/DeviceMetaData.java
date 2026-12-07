package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.oplus.aiunit.vision.n2t;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public class DeviceMetaData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new n2t();
    private boolean zzbs;
    private long zzbt;
    private final boolean zzbu;
    private final int zzv;

    public DeviceMetaData(int i, boolean z, long j, boolean z2) {
        this.zzv = i;
        this.zzbs = z;
        this.zzbt = j;
        this.zzbu = z2;
    }

    public long getMinAgeOfLockScreen() {
        return this.zzbt;
    }

    public boolean isChallengeAllowed() {
        return this.zzbu;
    }

    public boolean isLockScreenSolved() {
        return this.zzbs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, this.zzv);
        xoh.g(parcel, 2, isLockScreenSolved());
        xoh.z(parcel, 3, getMinAgeOfLockScreen());
        xoh.g(parcel, 4, isChallengeAllowed());
        xoh.b(parcel, iA);
    }
}
