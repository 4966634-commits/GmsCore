package com.oplus.compat.app;

import android.annotation.SuppressLint;
import android.app.IProcessObserver;
import android.os.RemoteException;
import com.oplus.aiunit.vision.jv9;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
class ActivityManagerNative$ProcessObserver extends IProcessObserver.Stub {
    private final jv9 mObserver;

    public ActivityManagerNative$ProcessObserver(jv9 jv9Var) {
    }

    public void onForegroundActivitiesChanged(int i, int i2, boolean z) throws RemoteException {
    }

    public void onForegroundServicesChanged(int i, int i2, int i3) throws RemoteException {
    }

    public void onProcessDied(int i, int i2) throws RemoteException {
    }
}
