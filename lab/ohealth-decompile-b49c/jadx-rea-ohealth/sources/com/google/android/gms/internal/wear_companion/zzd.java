package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public final class zzd extends zzi implements zzf {
    public zzd(IBinder iBinder) {
        super(iBinder, "com.android.vending.setup.IPlaySetupServiceV2");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzf
    public final Bundle zza(Bundle bundle) throws RemoteException {
        Parcel parcelZzb = zzb();
        int i = zzk.zza;
        parcelZzb.writeInt(1);
        bundle.writeToParcel(parcelZzb, 0);
        Parcel parcelZzc = zzc(14, parcelZzb);
        Bundle bundle2 = (Bundle) (parcelZzc.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcelZzc));
        parcelZzc.recycle();
        return bundle2;
    }
}
