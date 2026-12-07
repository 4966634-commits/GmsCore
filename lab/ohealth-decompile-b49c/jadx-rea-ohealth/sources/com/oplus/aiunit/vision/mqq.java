package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.SessionReadRequest;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class mqq implements Parcelable.Creator<SessionReadRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SessionReadRequest createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        ArrayList arrayListV = null;
        ArrayList arrayListV2 = null;
        ArrayList<String> arrayListT = null;
        IBinder iBinderG = null;
        long jK = 0;
        long jK2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        boolean zY4 = true;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 2:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 4:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 5:
                    arrayListV = SafeParcelReader.v(parcel, iF, DataType.CREATOR);
                    break;
                case 6:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, DataSource.CREATOR);
                    break;
                case 7:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 8:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 9:
                    arrayListT = SafeParcelReader.t(parcel, iF);
                    break;
                case 10:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 11:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 12:
                    zY4 = SafeParcelReader.y(parcel, iF);
                    break;
                case 13:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new SessionReadRequest(strR, strR2, jK, jK2, arrayListV, arrayListV2, zY, zY2, arrayListT, iBinderG, zY4, zY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SessionReadRequest[] newArray(int i) {
        return new SessionReadRequest[i];
    }
}
