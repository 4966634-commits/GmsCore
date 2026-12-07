package com.google.android.gms.activeunlock.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.activeunlock.DeviceIdentifier;
import com.google.android.gms.activeunlock.internal.ISettingsCallbacks;

/* loaded from: classes3.dex */
public interface ISettingsService extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.activeunlock_oem.zzb implements ISettingsService {

        public static class Proxy extends com.google.android.gms.internal.activeunlock_oem.zza implements ISettingsService {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.activeunlock.internal.ISettingsService");
            }

            @Override // com.google.android.gms.activeunlock.internal.ISettingsService
            public void getSettingsTileState(@NonNull ISettingsCallbacks iSettingsCallbacks, @NonNull DeviceIdentifier deviceIdentifier) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.activeunlock_oem.zzc.zzd(parcelZza, iSettingsCallbacks);
                com.google.android.gms.internal.activeunlock_oem.zzc.zzc(parcelZza, deviceIdentifier);
                zzb(1, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.activeunlock.internal.ISettingsService");
        }

        @NonNull
        public static ISettingsService asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.activeunlock.internal.ISettingsService");
            return iInterfaceQueryLocalInterface instanceof ISettingsService ? (ISettingsService) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.activeunlock_oem.zzb
        public boolean dispatchTransaction(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            ISettingsCallbacks iSettingsCallbacksAsInterface = ISettingsCallbacks.Stub.asInterface(parcel.readStrongBinder());
            DeviceIdentifier deviceIdentifier = (DeviceIdentifier) com.google.android.gms.internal.activeunlock_oem.zzc.zza(parcel, DeviceIdentifier.CREATOR);
            com.google.android.gms.internal.activeunlock_oem.zzc.zzb(parcel);
            getSettingsTileState(iSettingsCallbacksAsInterface, deviceIdentifier);
            parcel2.writeNoException();
            return true;
        }
    }

    void getSettingsTileState(@NonNull ISettingsCallbacks iSettingsCallbacks, @NonNull DeviceIdentifier deviceIdentifier) throws RemoteException;
}
