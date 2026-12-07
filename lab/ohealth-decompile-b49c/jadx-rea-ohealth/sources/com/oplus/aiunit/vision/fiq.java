package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.RawDataPoint;
import com.google.android.gms.fitness.data.Value;

/* loaded from: classes3.dex */
public final class fiq implements Parcelable.Creator<RawDataPoint> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ RawDataPoint createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        Value[] valueArr = null;
        int iH = 0;
        int iH2 = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 2:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 3:
                    valueArr = (Value[]) SafeParcelReader.u(parcel, iF, Value.CREATOR);
                    break;
                case 4:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 5:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new RawDataPoint(jK, jK2, valueArr, iH, iH2, jK3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ RawDataPoint[] newArray(int i) {
        return new RawDataPoint[i];
    }
}
