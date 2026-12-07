package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Field;

/* loaded from: classes3.dex */
public final class lvs implements Parcelable.Creator<Field> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Field createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        int iH = 0;
        Boolean boolZ = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                iH = SafeParcelReader.H(parcel, iF);
            } else if (iX != 3) {
                SafeParcelReader.O(parcel, iF);
            } else {
                boolZ = SafeParcelReader.z(parcel, iF);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Field(strR, iH, boolZ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Field[] newArray(int i) {
        return new Field[i];
    }
}
