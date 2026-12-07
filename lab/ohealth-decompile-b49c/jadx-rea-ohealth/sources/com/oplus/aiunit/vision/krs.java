package com.oplus.aiunit.vision;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class krs implements Parcelable.Creator<com.google.android.gms.auth.api.accounttransfer.zzo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzo createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 0;
        ArrayList<String> arrayListT = null;
        ArrayList<String> arrayListT2 = null;
        ArrayList<String> arrayListT3 = null;
        ArrayList<String> arrayListT4 = null;
        ArrayList<String> arrayListT5 = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                case 3:
                    arrayListT2 = SafeParcelReader.t(parcel, iF);
                    break;
                case 4:
                    arrayListT3 = SafeParcelReader.t(parcel, iF);
                    break;
                case 5:
                    arrayListT4 = SafeParcelReader.t(parcel, iF);
                    break;
                case 6:
                    arrayListT5 = SafeParcelReader.t(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new com.google.android.gms.auth.api.accounttransfer.zzo(iH, arrayListT, arrayListT2, arrayListT3, arrayListT4, arrayListT5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ com.google.android.gms.auth.api.accounttransfer.zzo[] newArray(int i) {
        return new com.google.android.gms.auth.api.accounttransfer.zzo[i];
    }
}
