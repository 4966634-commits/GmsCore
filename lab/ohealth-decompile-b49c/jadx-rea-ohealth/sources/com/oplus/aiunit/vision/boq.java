package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fitness.data.DataSource;
import com.google.android.gms.fitness.data.DataType;
import com.google.android.gms.fitness.request.zzap;

/* loaded from: classes3.dex */
public final class boq implements Parcelable.Creator<zzap> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzap createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        DataSource dataSource = null;
        DataType dataType = null;
        IBinder iBinderG = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderG2 = null;
        long jK = 0;
        long jK2 = 0;
        long jK3 = 0;
        long jK4 = 0;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    dataSource = (DataSource) SafeParcelReader.q(parcel, iF, DataSource.CREATOR);
                    break;
                case 2:
                    dataType = (DataType) SafeParcelReader.q(parcel, iF, DataType.CREATOR);
                    break;
                case 3:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 4:
                case 5:
                case 11:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 6:
                    jK = SafeParcelReader.K(parcel, iF);
                    break;
                case 7:
                    jK2 = SafeParcelReader.K(parcel, iF);
                    break;
                case 8:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 9:
                    jK3 = SafeParcelReader.K(parcel, iF);
                    break;
                case 10:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 12:
                    jK4 = SafeParcelReader.K(parcel, iF);
                    break;
                case 13:
                    iBinderG2 = SafeParcelReader.G(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzap(dataSource, dataType, iBinderG, jK, jK2, pendingIntent, jK3, iH, jK4, iBinderG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzap[] newArray(int i) {
        return new zzap[i];
    }
}
