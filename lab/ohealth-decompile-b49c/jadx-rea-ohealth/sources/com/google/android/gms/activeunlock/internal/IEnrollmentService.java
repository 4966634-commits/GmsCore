package com.google.android.gms.activeunlock.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks;

/* loaded from: classes3.dex */
public interface IEnrollmentService extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.activeunlock_oem.zzb implements IEnrollmentService {

        public static class Proxy extends com.google.android.gms.internal.activeunlock_oem.zza implements IEnrollmentService {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.activeunlock.internal.IEnrollmentService");
            }

            @Override // com.google.android.gms.activeunlock.internal.IEnrollmentService
            public void isEnrolledAsAssociatedDevice(@NonNull IEnrollmentCallbacks iEnrollmentCallbacks, @NonNull DeviceIdentifier deviceIdentifier) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.activeunlock_oem.zzc.zzd(parcelZza, iEnrollmentCallbacks);
                com.google.android.gms.internal.activeunlock_oem.zzc.zzc(parcelZza, deviceIdentifier);
                zzb(1, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.activeunlock.internal.IEnrollmentService");
        }

        @NonNull
        public static IEnrollmentService asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.activeunlock.internal.IEnrollmentService");
            return iInterfaceQueryLocalInterface instanceof IEnrollmentService ? (IEnrollmentService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.activeunlock_oem.zzb
        public boolean dispatchTransaction(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            IEnrollmentCallbacks iEnrollmentCallbacksAsInterface = IEnrollmentCallbacks.Stub.asInterface(parcel.readStrongBinder());
            DeviceIdentifier deviceIdentifier = (DeviceIdentifier) com.google.android.gms.internal.activeunlock_oem.zzc.zza(parcel, DeviceIdentifier.CREATOR);
            com.google.android.gms.internal.activeunlock_oem.zzc.zzb(parcel);
            isEnrolledAsAssociatedDevice(iEnrollmentCallbacksAsInterface, deviceIdentifier);
            parcel2.writeNoException();
            return true;
        }
    }

    void isEnrolledAsAssociatedDevice(@NonNull IEnrollmentCallbacks iEnrollmentCallbacks, @NonNull DeviceIdentifier deviceIdentifier) throws RemoteException;
}
