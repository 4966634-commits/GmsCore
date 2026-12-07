package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzcd;
import com.google.android.gms.pay.zzcf;

/* loaded from: classes3.dex */
public final class b0r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        Bitmap bitmap = null;
        Bitmap bitmap2 = null;
        String strR2 = null;
        String strR3 = null;
        PendingIntent pendingIntent = null;
        zzcf zzcfVar = null;
        int iH = 0;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 3:
                    bitmap = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
                    break;
                case 4:
                    bitmap2 = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
                    break;
                case 5:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 7:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 8:
                    zzcfVar = (zzcf) SafeParcelReader.q(parcel, iF, zzcf.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzcd(iH, strR, bitmap, bitmap2, strR2, strR3, pendingIntent, zzcfVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcd[i];
    }
}
