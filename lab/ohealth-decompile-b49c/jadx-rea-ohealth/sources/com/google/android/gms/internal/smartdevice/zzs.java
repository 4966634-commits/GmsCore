package com.google.android.gms.internal.smartdevice;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.directtransfer.DirectTransferConfigurations;

/* loaded from: classes3.dex */
public final class zzs extends zza implements IInterface {
    public zzs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.smartdevice.directtransfer.internal.ISourceDirectTransferService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzr zzrVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzrVar);
        zzc(2, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzr zzrVar, DirectTransferConfigurations directTransferConfigurations, ParcelFileDescriptor[] parcelFileDescriptorArr, zzi zziVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzrVar);
        zzc.zzc(parcelZza, directTransferConfigurations);
        parcelZza.writeTypedArray(parcelFileDescriptorArr, 0);
        parcelZza.writeStrongBinder(zziVar);
        zzc(1, parcelZza);
    }
}
