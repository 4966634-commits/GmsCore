package com.oplus.aiunit.vision;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class oeq implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        ArrayList arrayListV = null;
        Account account = null;
        String strR = null;
        String strR2 = null;
        ArrayList arrayListV2 = null;
        String strR3 = null;
        int iH = 0;
        boolean zY = false;
        boolean zY2 = false;
        boolean zY3 = false;
        while (parcel.dataPosition() < iP) {
            int iF = SafeParcelReader.F(parcel);
            switch (SafeParcelReader.x(iF)) {
                case 1:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 2:
                    arrayListV = SafeParcelReader.v(parcel, iF, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.q(parcel, iF, Account.CREATOR);
                    break;
                case 4:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 5:
                    zY2 = SafeParcelReader.y(parcel, iF);
                    break;
                case 6:
                    zY3 = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    strR = SafeParcelReader.r(parcel, iF);
                    break;
                case 8:
                    strR2 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    arrayListV2 = SafeParcelReader.v(parcel, iF, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                case 10:
                    strR3 = SafeParcelReader.r(parcel, iF);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new GoogleSignInOptions(iH, arrayListV, account, zY, zY2, zY3, strR, strR2, arrayListV2, strR3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInOptions[i];
    }
}
