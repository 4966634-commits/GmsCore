package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.SleepClassifyEvent;

/* loaded from: classes3.dex */
public final class xkq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        int iH4 = 0;
        int iH5 = 0;
        int iH6 = 0;
        int iH7 = 0;
        boolean zY = false;
        int iH8 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 4:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    iH5 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    iH6 = SafeParcelReader.H(parcel, iF);
                    break;
                case 7:
                    iH7 = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    iH8 = SafeParcelReader.H(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SleepClassifyEvent(iH, iH2, iH3, iH4, iH5, iH6, iH7, zY, iH8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SleepClassifyEvent[i];
    }
}
