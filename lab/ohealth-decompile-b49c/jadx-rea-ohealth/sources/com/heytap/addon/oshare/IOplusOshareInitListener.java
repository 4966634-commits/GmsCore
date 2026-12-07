package com.heytap.addon.oshare;

import android.os.Binder;
import android.os.IInterface;
import android.os.RemoteException;

/* loaded from: classes8.dex */
public interface IOplusOshareInitListener extends IInterface {

    public static abstract class Stub extends Binder implements IOplusOshareInitListener {
    }

    void onShareInit() throws RemoteException;

    void onShareUninit() throws RemoteException;
}
