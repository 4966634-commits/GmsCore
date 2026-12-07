package com.google.android.gms.wearable;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzo implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        ArrayList<String> arrayListT = null;
        ArrayList<String> arrayListT2 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                arrayListV = SafeParcelReader.v(parcel, iF, DataItemFilter.CREATOR);
            } else if (iX == 2) {
                arrayListT = SafeParcelReader.t(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                arrayListT2 = SafeParcelReader.t(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new ConnectionRestrictions(arrayListV, arrayListT, arrayListT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ConnectionRestrictions[i];
    }
}
