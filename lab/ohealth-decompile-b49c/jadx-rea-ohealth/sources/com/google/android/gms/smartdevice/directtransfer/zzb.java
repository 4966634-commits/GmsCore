package com.google.android.gms.smartdevice.directtransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.smartdevice.d2d.AuthenticatingUser;
import com.google.android.gms.smartdevice.d2d.BootstrapAccount;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class zzb implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iP = SafeParcelReader.P(parcel);
        String strR = null;
        String strR2 = null;
        String strR3 = null;
        String strR4 = null;
        String strR5 = null;
        AccountPickerOptions accountPickerOptions = null;
        String strR6 = null;
        String strR7 = null;
        AuthenticatingUser authenticatingUser = null;
        ArrayList arrayListV = null;
        UiCustomization uiCustomization = null;
        boolean zY = false;
        int iH = 0;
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
                    strR4 = SafeParcelReader.r(parcel, iF);
                    break;
                case 5:
                    strR5 = SafeParcelReader.r(parcel, iF);
                    break;
                case 6:
                    zY = SafeParcelReader.y(parcel, iF);
                    break;
                case 7:
                    accountPickerOptions = (AccountPickerOptions) SafeParcelReader.q(parcel, iF, AccountPickerOptions.CREATOR);
                    break;
                case 8:
                    strR6 = SafeParcelReader.r(parcel, iF);
                    break;
                case 9:
                    strR7 = SafeParcelReader.r(parcel, iF);
                    break;
                case 10:
                    authenticatingUser = (AuthenticatingUser) SafeParcelReader.q(parcel, iF, AuthenticatingUser.CREATOR);
                    break;
                case 11:
                    arrayListV = SafeParcelReader.v(parcel, iF, BootstrapAccount.CREATOR);
                    break;
                case 12:
                    iH = SafeParcelReader.H(parcel, iF);
                    break;
                case 13:
                    uiCustomization = (UiCustomization) SafeParcelReader.q(parcel, iF, UiCustomization.CREATOR);
                    break;
                default:
                    SafeParcelReader.O(parcel, iF);
                    break;
            }
        }
        SafeParcelReader.w(parcel, iP);
        return new DirectTransferConfigurations(strR, strR2, strR3, strR4, strR5, zY, accountPickerOptions, strR6, strR7, authenticatingUser, arrayListV, iH, uiCustomization);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new DirectTransferConfigurations[i];
    }
}
