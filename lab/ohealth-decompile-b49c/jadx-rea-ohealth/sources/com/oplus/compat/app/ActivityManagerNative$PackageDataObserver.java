package com.oplus.compat.app;

import android.annotation.SuppressLint;
import android.content.pm.IPackageDataObserver;
import android.os.RemoteException;
import com.oplus.aiunit.vision.lu9;

@SuppressLint({"NewApi"})
/* loaded from: classes7.dex */
class ActivityManagerNative$PackageDataObserver extends IPackageDataObserver.Stub {
    private final lu9 mObserverNative;

    public ActivityManagerNative$PackageDataObserver(lu9 lu9Var) {
    }

    public void onRemoveCompleted(String str, boolean z) throws RemoteException {
    }
}
