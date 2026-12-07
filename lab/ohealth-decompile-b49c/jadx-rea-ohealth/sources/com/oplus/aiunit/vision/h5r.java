package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.BleDevice;
import com.google.android.gms.fitness.data.DataType;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h5r implements Parcelable.Creator<BleDevice> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BleDevice createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        ArrayList<String> arrayListT = null;
        ArrayList arrayListV = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            int iX = SafeParcelReader.x(iF);
            if (iX == 1) {
                strR = SafeParcelReader.r(parcel, iF);
            } else if (iX == 2) {
                strR2 = SafeParcelReader.r(parcel, iF);
            } else if (iX == 3) {
                arrayListT = SafeParcelReader.t(parcel, iF);
            } else if (iX != 4) {
                SafeParcelReader.O(parcel, iF);
            } else {
                arrayListV = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new BleDevice(strR, strR2, arrayListT, arrayListV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ BleDevice[] newArray(int i) {
        return new BleDevice[i];
    }
}
