package com.google.android.gms.internal.smartdevice;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.d2d.AccountTransferResult;

/* loaded from: classes3.dex */
public interface zzi extends IInterface {
    void zzb(AccountTransferResult[] accountTransferResultArr) throws RemoteException;

    void zzc(int i, String str) throws RemoteException;

    void zzd(PendingIntent pendingIntent) throws RemoteException;
}
