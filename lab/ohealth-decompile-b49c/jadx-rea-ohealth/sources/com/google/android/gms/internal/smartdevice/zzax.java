package com.google.android.gms.internal.smartdevice;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.smartdevice.postsetup.ConnectionHint;
import com.google.android.gms.smartdevice.postsetup.HandshakeData;
import com.google.android.gms.smartdevice.postsetup.PostSetupAuthData;
import com.google.android.gms.smartdevice.postsetup.StartServiceResponse;

/* loaded from: classes3.dex */
public interface zzax extends IInterface {
    void zza(Status status, StartServiceResponse startServiceResponse) throws RemoteException;

    void zzb(Status status, ConnectionHint connectionHint) throws RemoteException;

    void zzc(Status status, HandshakeData handshakeData) throws RemoteException;

    void zzd(Status status, PostSetupAuthData postSetupAuthData) throws RemoteException;

    void zze(Status status, HandshakeData handshakeData) throws RemoteException;

    void zzf(Status status, HandshakeData handshakeData) throws RemoteException;

    void zzg(Status status, Bundle bundle) throws RemoteException;

    void zzh(Status status) throws RemoteException;

    void zzi(Status status) throws RemoteException;
}
