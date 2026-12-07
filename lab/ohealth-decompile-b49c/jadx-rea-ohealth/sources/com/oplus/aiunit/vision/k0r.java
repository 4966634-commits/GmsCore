package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.pay.zzcf;

/* loaded from: classes3.dex */
public final class k0r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        PendingIntent pendingIntent = null;
        String strR4 = null;
        PendingIntent pendingIntent2 = null;
        Bitmap bitmap = null;
        Bitmap[] bitmapArr = null;
        com.google.android.gms.pay.zzc zzcVar = null;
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
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 5:
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    pendingIntent2 = (PendingIntent) SafeParcelReader.q(parcel, iF, PendingIntent.CREATOR);
                    break;
                case 7:
                    bitmap = (Bitmap) SafeParcelReader.q(parcel, iF, Bitmap.CREATOR);
                    break;
                case 8:
                    bitmapArr = (Bitmap[]) SafeParcelReader.u(parcel, iF, Bitmap.CREATOR);
                    break;
                case 9:
                    zzcVar = (com.google.android.gms.pay.zzc) SafeParcelReader.q(parcel, iF, com.google.android.gms.pay.zzc.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzcf(strR, strR2, strR3, pendingIntent, strR4, pendingIntent2, bitmap, bitmapArr, zzcVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzcf[i];
    }
}
