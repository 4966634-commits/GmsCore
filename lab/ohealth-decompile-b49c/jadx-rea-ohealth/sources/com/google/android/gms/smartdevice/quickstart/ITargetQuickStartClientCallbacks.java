package com.google.android.gms.smartdevice.quickstart;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public interface ITargetQuickStartClientCallbacks extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.smartdevice.zzb implements ITargetQuickStartClientCallbacks {

        public static class Proxy extends com.google.android.gms.internal.smartdevice.zza implements ITargetQuickStartClientCallbacks {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.smartdevice.quickstart.ITargetQuickStartClientCallbacks");
            }

            @Override // com.google.android.gms.smartdevice.quickstart.ITargetQuickStartClientCallbacks
            public void onDisconnected() throws RemoteException {
                zzb(2, zza());
            }

            @Override // com.google.android.gms.smartdevice.quickstart.ITargetQuickStartClientCallbacks
            public void onEvent(@NonNull QuickStartTargetEventData quickStartTargetEventData) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.smartdevice.zzc.zzc(parcelZza, quickStartTargetEventData);
                zzb(1, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.smartdevice.quickstart.ITargetQuickStartClientCallbacks");
        }

        @NonNull
        public static ITargetQuickStartClientCallbacks asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.smartdevice.quickstart.ITargetQuickStartClientCallbacks");
            return iInterfaceQueryLocalInterface instanceof ITargetQuickStartClientCallbacks ? (ITargetQuickStartClientCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.smartdevice.zzb
        public boolean dispatchTransaction(int i, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                QuickStartTargetEventData quickStartTargetEventData = (QuickStartTargetEventData) com.google.android.gms.internal.smartdevice.zzc.zza(parcel, QuickStartTargetEventData.CREATOR);
                com.google.android.gms.internal.smartdevice.zzc.zzb(parcel);
                onEvent(quickStartTargetEventData);
            } else {
                if (i != 2) {
                    return false;
                }
                onDisconnected();
            }
            parcel2.writeNoException();
            return true;
        }
    }

    void onDisconnected() throws RemoteException;

    void onEvent(@NonNull QuickStartTargetEventData quickStartTargetEventData) throws RemoteException;
}
