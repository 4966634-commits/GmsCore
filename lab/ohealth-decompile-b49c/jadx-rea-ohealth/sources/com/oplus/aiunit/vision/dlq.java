package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.SleepSegmentEvent;

/* loaded from: classes3.dex */
public final class dlq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                jK = SafeParcelReader.K(parcel, iF);
            } else if (iX == 2) {
                jK2 = SafeParcelReader.K(parcel, iF);
            } else if (iX == 3) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX != 5) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH3 = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SleepSegmentEvent(jK, jK2, iH, iH2, iH3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SleepSegmentEvent[i];
    }
}
