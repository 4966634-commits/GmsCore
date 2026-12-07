package com.google.android.gms.activeunlock.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public interface IEnrollmentCallbacks extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.activeunlock_oem.zzb implements IEnrollmentCallbacks {

        public static class Proxy extends com.google.android.gms.internal.activeunlock_oem.zza implements IEnrollmentCallbacks {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks");
            }

            @Override // com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks
            public void onIsEnrolledAsAssociatedDevice(@NonNull Status status, boolean z) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.activeunlock_oem.zzc.zzc(parcelZza, status);
                parcelZza.writeInt(z ? 1 : 0);
                zzc(1, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks");
        }

        @NonNull
        public static IEnrollmentCallbacks asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.activeunlock.internal.IEnrollmentCallbacks");
            return iInterfaceQueryLocalInterface instanceof IEnrollmentCallbacks ? (IEnrollmentCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.activeunlock_oem.zzb
        public boolean dispatchTransaction(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            Status status = (Status) com.google.android.gms.internal.activeunlock_oem.zzc.zza(parcel, Status.CREATOR);
            int i3 = parcel.readInt();
            com.google.android.gms.internal.activeunlock_oem.zzc.zzb(parcel);
            onIsEnrolledAsAssociatedDevice(status, i3 != 0);
            return true;
        }
    }

    void onIsEnrolledAsAssociatedDevice(@NonNull Status status, boolean z) throws RemoteException;
}
