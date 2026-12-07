package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.data.Session;
import com.google.android.gms.fitness.request.DataDeleteRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l7s implements Parcelable.Creator<DataDeleteRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataDeleteRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        long jK = 0;
        long jK2 = 0;
        ArrayList arrayListV = null;
        ArrayList arrayListV2 = null;
        ArrayList arrayListV3 = null;
        IBinder iBinderG = null;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = false;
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
                    arrayListV = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
                    break;
                case 4:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
                    break;
                case 5:
                    arrayListV3 = SafeParcelReader.v(parcel, iF, Session.CREATOR);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 8:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 9:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 10:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 11:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DataDeleteRequest(jK, jK2, arrayListV, arrayListV2, arrayListV3, zY, zY2, zY3, zY4, iBinderG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataDeleteRequest[] newArray(int i) {
        return new DataDeleteRequest[i];
    }
}
