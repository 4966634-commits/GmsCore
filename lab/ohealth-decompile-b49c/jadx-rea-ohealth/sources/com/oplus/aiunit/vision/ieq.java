package com.oplus.aiunit.vision;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* loaded from: classes3.dex */
public final class ieq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String[] strArrS = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleF = null;
        int iH = 0;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strArrS = SafeParcelReader.s(parcel, iF);
            } else if (iX == 2) {
                cursorWindowArr = (CursorWindow[]) SafeParcelReader.u(parcel, iF, CursorWindow.CREATOR);
            } else if (iX == 3) {
                iH2 = SafeParcelReader.H(parcel, iF);
            } else if (iX == 4) {
                bundleF = SafeParcelReader.f(parcel, iF);
            } else if (iX != 1000) {
                SafeParcelReader.O(parcel, iF);
            } else {
                iH = SafeParcelReader.H(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        DataHolder dataHolder = new DataHolder(iH, strArrS, cursorWindowArr, iH2, bundleF);
        dataHolder.zaa();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new DataHolder[i];
    }
}
