package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzdd;
import com.google.android.gms.internal.location.zzdf;

/* loaded from: classes3.dex */
public final class m6r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        int iH = 1;
        zzdd zzddVar = null;
        IBinder iBinderG = null;
        IBinder iBinderG2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderG3 = null;
        String strR = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    zzddVar = (zzdd) SafeParcelReader.q(parcel, iF, zzdd.CREATOR);
                    break;
                case 3:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderG2 = SafeParcelReader.G(parcel, iF);
                    break;
                case 6:
                    iBinderG3 = SafeParcelReader.G(parcel, iF);
                    break;
                case 7:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 8:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzdf(iH, zzddVar, iBinderG, iBinderG2, pendingIntent, iBinderG3, strR);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzdf[i];
    }
}
