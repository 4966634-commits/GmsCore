package com.google.android.gms.internal.smartdevice;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;

/* loaded from: classes3.dex */
public abstract class zzh extends zzb implements zzi {
    public zzh() {
        super("com.google.android.gms.smartdevice.d2d.internal.IDirectTransferListener");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzb
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            AccountTransferResult[] accountTransferResultArr = (AccountTransferResult[]) parcel.createTypedArray(AccountTransferResult.CREATOR);
            zzc.zzb(parcel);
            zzb(accountTransferResultArr);
        } else if (i == 2) {
            PendingIntent pendingIntent = (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR);
            zzc.zzb(parcel);
            zzd(pendingIntent);
        } else {
            if (i != 3) {
                return false;
            }
            int i3 = parcel.readInt();
            String string = parcel.readString();
            zzc.zzb(parcel);
            zzc(i3, string);
        }
        parcel2.writeNoException();
        return true;
    }
}
