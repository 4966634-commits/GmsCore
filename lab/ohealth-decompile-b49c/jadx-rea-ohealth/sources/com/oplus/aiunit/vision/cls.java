package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.DataReadRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class cls implements Parcelable.Creator<DataReadRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataReadRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        ArrayList arrayListV2 = null;
        ArrayList arrayListV3 = null;
        ArrayList arrayListV4 = null;
        DataSource dataSource = null;
        IBinder iBinderG = null;
        ArrayList<Long> arrayListN = null;
        ArrayList<Long> arrayListN2 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    arrayListV = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
                    break;
                case 2:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
                    break;
                case 3:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 4:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 5:
                    arrayListV3 = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
                    break;
                case 6:
                    arrayListV4 = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
                    break;
                case 7:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 8:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 9:
                    dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
                    break;
                case 10:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 11:
                case 15:
                case 16:
                case 17:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 12:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 13:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 14:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 18:
                    arrayListN = SafeParcelReader.n(parcel, iF);
                    break;
                case 19:
                    arrayListN2 = SafeParcelReader.n(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataReadRequest(arrayListV, arrayListV2, jK, jK2, arrayListV3, arrayListV4, iH, jK3, dataSource, iH2, zY, zY2, iBinderG, arrayListN, arrayListN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataReadRequest[] newArray(int i) {
        return new DataReadRequest[i];
    }
}
