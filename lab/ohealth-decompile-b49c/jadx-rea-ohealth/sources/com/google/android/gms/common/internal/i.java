package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class i implements Parcelable.Creator {
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 1, getServiceRequest.zzc);
        xoh.u(parcel, 2, getServiceRequest.zzd);
        xoh.u(parcel, 3, getServiceRequest.zze);
        xoh.H(parcel, 4, getServiceRequest.zzf, false);
        xoh.t(parcel, 5, getServiceRequest.zzg, false);
        xoh.K(parcel, 6, getServiceRequest.zzh, i, false);
        xoh.j(parcel, 7, getServiceRequest.zzi, false);
        xoh.F(parcel, 8, getServiceRequest.zzj, i, false);
        xoh.K(parcel, 10, getServiceRequest.zzk, i, false);
        xoh.K(parcel, 11, getServiceRequest.zzl, i, false);
        xoh.g(parcel, 12, getServiceRequest.zzm);
        xoh.u(parcel, 13, getServiceRequest.zzn);
        xoh.g(parcel, 14, getServiceRequest.zzo);
        xoh.H(parcel, 15, getServiceRequest.getAttributionTag(), false);
        xoh.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        Scope[] scopeArr = GetServiceRequest.zza;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.zzb;
        Feature[] featureArr2 = featureArr;
        String strR = null;
        IBinder iBinderG = null;
        Account account = null;
        String strR2 = null;
        int iH = 0;
        int iH2 = 0;
        int iH3 = 0;
        boolean zY = false;
        int iH4 = 0;
        boolean zY2 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    iH2 = SafeParcelReader.H(parcel, iF);
                    break;
                case 3:
                    iH3 = SafeParcelReader.H(parcel, iF);
                    break;
                case 4:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    iBinderG = SafeParcelReader.G(parcel, iF);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.u(parcel, iF, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.f(parcel, iF);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.q(parcel, iF, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
                case 10:
                    featureArr = (Feature[]) SafeParcelReader.u(parcel, iF, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) SafeParcelReader.u(parcel, iF, Feature.CREATOR);
                    break;
                case 12:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 13:
                    iH4 = SafeParcelReader.H(parcel, iF);
                    break;
                case 14:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 15:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GetServiceRequest(iH, iH2, iH3, strR, iBinderG, scopeArr, bundle, account, featureArr, featureArr2, zY, iH4, zY2, strR2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GetServiceRequest[i];
    }
}
