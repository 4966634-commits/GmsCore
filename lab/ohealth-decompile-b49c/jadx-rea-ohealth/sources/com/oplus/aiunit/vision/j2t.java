package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.mlkit_vision_barcode.zzt;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* loaded from: classes3.dex */
public final class j2t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        double dB = 0.0d;
        int iH = 0;
        int iH2 = 0;
        boolean zY = false;
        String strR = null;
        String strR2 = null;
        Point[] pointArr = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzn zznVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzq zzqVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzr zzrVar = null;
        zzt zztVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzs zzsVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzo zzoVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzk zzkVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzl zzlVar = null;
        com.google.android.gms.internal.mlkit_vision_barcode.zzm zzmVar = null;
        byte[] bArrG = null;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 2:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 4:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 6:
                    pointArr = (Point[]) SafeParcelReader.u(parcel, iF, Point.CREATOR);
                    break;
                case 7:
                    zznVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzn) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzn.CREATOR);
                    break;
                case 8:
                    zzqVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzq) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzq.CREATOR);
                    break;
                case 9:
                    zzrVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzr) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzr.CREATOR);
                    break;
                case 10:
                    zztVar = (zzt) SafeParcelReader.q(parcel, iF, zzt.CREATOR);
                    break;
                case 11:
                    zzsVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzs) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzs.CREATOR);
                    break;
                case 12:
                    zzoVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzo) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzo.CREATOR);
                    break;
                case 13:
                    zzkVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzk) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzk.CREATOR);
                    break;
                case 14:
                    zzlVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzl) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzl.CREATOR);
                    break;
                case 15:
                    zzmVar = (com.google.android.gms.internal.mlkit_vision_barcode.zzm) SafeParcelReader.q(parcel, iF, com.google.android.gms.internal.mlkit_vision_barcode.zzm.CREATOR);
                    break;
                case 16:
                    bArrG = SafeParcelReader.g(parcel, iF);
                    break;
                case 17:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 18:
                    dB = SafeParcelReader.B(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new zzu(iH, strR, strR2, iH2, pointArr, zznVar, zzqVar, zzrVar, zztVar, zzsVar, zzoVar, zzkVar, zzlVar, zzmVar, bArrG, zY, dB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzu[i];
    }
}
