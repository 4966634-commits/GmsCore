package com.heytap.addon.oshare;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes8.dex */
public interface IOplusOshareCallback extends IInterface {

    public static abstract class Stub extends Binder implements IOplusOshareCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.addon.oshare.IOplusOshareCallback
        public void onDeviceChanged(List<Object> list) throws RemoteException {
        }

        @Override // com.heytap.addon.oshare.IOplusOshareCallback
        public void onSendSwitchChanged(boolean z) throws RemoteException {
        }
    }

    void onDeviceChanged(List<Object> list) throws RemoteException;

    void onSendSwitchChanged(boolean z) throws RemoteException;
}
