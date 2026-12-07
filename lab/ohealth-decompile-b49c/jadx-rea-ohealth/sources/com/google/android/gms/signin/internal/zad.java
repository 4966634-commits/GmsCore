package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.base.zab;
import com.oplus.aiunit.vision.ldq;

/* loaded from: classes3.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                ldq.d(parcel);
                break;
            case 4:
                ldq.d(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                ldq.d(parcel);
                break;
            case 7:
                ldq.d(parcel);
                break;
            case 8:
                zak zakVar = (zak) ldq.a(parcel, zak.CREATOR);
                ldq.d(parcel);
                zab(zakVar);
                break;
            case 9:
                ldq.d(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
