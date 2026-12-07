package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.Value;

/* loaded from: classes3.dex */
public final class knq implements Parcelable.Creator<Value> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Value createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        boolean zY = false;
        float fD = 0.0f;
        String strR = null;
        Bundle bundleF = null;
        int[] iArrK = null;
        float[] fArrJ = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 3:
                    fD = SafeParcelReader.D(parcel, iF);
                    break;
                case 4:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    bundleF = SafeParcelReader.f(parcel, iF);
                    break;
                case 6:
                    iArrK = SafeParcelReader.k(parcel, iF);
                    break;
                case 7:
                    fArrJ = SafeParcelReader.j(parcel, iF);
                    break;
                case 8:
                    bArrG = SafeParcelReader.g(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new Value(iH, zY, fD, strR, bundleF, iArrK, fArrJ, bArrG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Value[] newArray(int i) {
        return new Value[i];
    }
}
