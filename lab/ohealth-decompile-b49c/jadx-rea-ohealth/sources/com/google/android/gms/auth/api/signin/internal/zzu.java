package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.sgr;

/* loaded from: classes3.dex */
public abstract class zzu extends com.google.android.gms.internal.p000authapi.zzc implements zzr {
    public zzu() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.p000authapi.zzc
    public final boolean zzc(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 101:
                zzc((GoogleSignInAccount) sgr.a(parcel, GoogleSignInAccount.CREATOR), (Status) sgr.a(parcel, Status.CREATOR));
                break;
            case 102:
                zze((Status) sgr.a(parcel, Status.CREATOR));
                break;
            case 103:
                zzf((Status) sgr.a(parcel, Status.CREATOR));
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
