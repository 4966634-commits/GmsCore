package com.google.android.gms.internal.smartdevice;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.smartdevice.postsetup.ConnectionHint;
import com.google.android.gms.smartdevice.postsetup.HandshakeData;
import com.google.android.gms.smartdevice.postsetup.PostSetupAuthData;
import com.google.android.gms.smartdevice.postsetup.StartServiceResponse;

/* loaded from: classes3.dex */
public abstract class zzaw extends zzb implements zzax {
    public zzaw() {
        super("com.google.android.gms.smartdevice.postsetup.internal.IPostSetupPairCallbacks");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzb
    public final boolean dispatchTransaction(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                Status status = (Status) zzc.zza(parcel, Status.CREATOR);
                ConnectionHint connectionHint = (ConnectionHint) zzc.zza(parcel, ConnectionHint.CREATOR);
                zzc.zzb(parcel);
                zzb(status, connectionHint);
                return true;
            case 2:
                Status status2 = (Status) zzc.zza(parcel, Status.CREATOR);
                HandshakeData handshakeData = (HandshakeData) zzc.zza(parcel, HandshakeData.CREATOR);
                zzc.zzb(parcel);
                zze(status2, handshakeData);
                return true;
            case 3:
                Status status3 = (Status) zzc.zza(parcel, Status.CREATOR);
                HandshakeData handshakeData2 = (HandshakeData) zzc.zza(parcel, HandshakeData.CREATOR);
                zzc.zzb(parcel);
                zzc(status3, handshakeData2);
                return true;
            case 4:
                Status status4 = (Status) zzc.zza(parcel, Status.CREATOR);
                HandshakeData handshakeData3 = (HandshakeData) zzc.zza(parcel, HandshakeData.CREATOR);
                zzc.zzb(parcel);
                zzf(status4, handshakeData3);
                return true;
            case 5:
                Status status5 = (Status) zzc.zza(parcel, Status.CREATOR);
                PostSetupAuthData postSetupAuthData = (PostSetupAuthData) zzc.zza(parcel, PostSetupAuthData.CREATOR);
                zzc.zzb(parcel);
                zzd(status5, postSetupAuthData);
                return true;
            case 6:
                Status status6 = (Status) zzc.zza(parcel, Status.CREATOR);
                Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                zzg(status6, bundle);
                return true;
            case 7:
                Status status7 = (Status) zzc.zza(parcel, Status.CREATOR);
                zzc.zzb(parcel);
                zzh(status7);
                return true;
            case 8:
                Status status8 = (Status) zzc.zza(parcel, Status.CREATOR);
                StartServiceResponse startServiceResponse = (StartServiceResponse) zzc.zza(parcel, StartServiceResponse.CREATOR);
                zzc.zzb(parcel);
                zza(status8, startServiceResponse);
                return true;
            case 9:
                Status status9 = (Status) zzc.zza(parcel, Status.CREATOR);
                zzc.zzb(parcel);
                zzi(status9);
                return true;
            default:
                return false;
        }
    }
}
