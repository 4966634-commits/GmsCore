package com.google.android.gms.activeunlock.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.activeunlock.SettingsTileState;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public interface ISettingsCallbacks extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.activeunlock_oem.zzb implements ISettingsCallbacks {

        public static class Proxy extends com.google.android.gms.internal.activeunlock_oem.zza implements ISettingsCallbacks {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.activeunlock.internal.ISettingsCallbacks");
            }

            @Override // com.google.android.gms.activeunlock.internal.ISettingsCallbacks
            public void onGetSettingsTileState(@NonNull Status status, @NonNull SettingsTileState settingsTileState) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.activeunlock_oem.zzc.zzc(parcelZza, status);
                com.google.android.gms.internal.activeunlock_oem.zzc.zzc(parcelZza, settingsTileState);
                zzc(1, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.activeunlock.internal.ISettingsCallbacks");
        }

        @NonNull
        public static ISettingsCallbacks asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.activeunlock.internal.ISettingsCallbacks");
            return iInterfaceQueryLocalInterface instanceof ISettingsCallbacks ? (ISettingsCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.activeunlock_oem.zzb
        public boolean dispatchTransaction(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                return false;
            }
            Status status = (Status) com.google.android.gms.internal.activeunlock_oem.zzc.zza(parcel, Status.CREATOR);
            SettingsTileState settingsTileState = (SettingsTileState) com.google.android.gms.internal.activeunlock_oem.zzc.zza(parcel, SettingsTileState.CREATOR);
            com.google.android.gms.internal.activeunlock_oem.zzc.zzb(parcel);
            onGetSettingsTileState(status, settingsTileState);
            return true;
        }
    }

    void onGetSettingsTileState(@NonNull Status status, @Nullable SettingsTileState settingsTileState) throws RemoteException;
}
