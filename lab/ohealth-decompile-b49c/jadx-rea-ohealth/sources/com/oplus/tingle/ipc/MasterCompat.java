package com.oplus.tingle.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.system.Os;
import com.heytap.tingle.ipc.IMaster;
import com.oplus.aiunit.vision.lde;
import com.oplus.aiunit.vision.mz3;
import com.oplus.aiunit.vision.r2b;

/* loaded from: classes12.dex */
public class MasterCompat extends IMaster.Stub {
    private static final String TAG = "Master";
    private static final Object mLock = new Object();
    private static volatile MasterCompat sInstance;

    private MasterCompat() {
    }

    public static MasterCompat getInstance() {
        if (sInstance == null) {
            synchronized (mLock) {
                try {
                    if (sInstance == null) {
                        sInstance = new MasterCompat();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void transactRemote(Parcel parcel, Parcel parcel2, int i) throws RemoteException {
        IBinder strongBinder = parcel.readStrongBinder();
        int i2 = parcel.readInt();
        parcel.readStringArray();
        if (lde.a().d() && !lde.a().e(strongBinder.getInterfaceDescriptor(), i2)) {
            throw new SecurityException("Tingle Authentication Failed.");
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.appendFrom(parcel, parcel.dataPosition(), parcel.dataAvail());
            try {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                strongBinder.transact(i2, parcelObtain, parcel2, i);
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            } finally {
                parcelObtain.recycle();
            }
        } catch (Throwable th) {
            r2b.c(TAG, "appendFrom failed: " + th.toString(), new Object[0]);
        }
    }

    @Override // com.heytap.tingle.ipc.IMaster
    public int getUid() throws RemoteException {
        return Os.getuid();
    }

    @Override // com.heytap.tingle.ipc.IMaster.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface(mz3.c());
        transactRemote(parcel, parcel2, i2);
        return true;
    }
}
