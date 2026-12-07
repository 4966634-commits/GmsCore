package com.heytap.epona.ipc.local;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.epona.IRemoteTransfer;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.bz6;
import com.oplus.aiunit.vision.db6;
import com.oplus.aiunit.vision.mde;
import com.oplus.aiunit.vision.o2b;
import com.oplus.aiunit.vision.q3f;
import com.oplus.aiunit.vision.zn2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class RemoteTransfer extends IRemoteTransfer.Stub {
    public static final String APP_PLATFORM_PACKAGE_NAME = "com.heytap.appplatform";
    private static final String TAG = "RemoteTransfer";
    private static volatile RemoteTransfer sInstance;
    private Map<String, IRemoteTransfer> mTransferCache = new HashMap();

    private RemoteTransfer() {
    }

    public static /* synthetic */ void b(ITransferCallback iTransferCallback, Response response) {
        try {
            iTransferCallback.onReceive(response);
        } catch (RemoteException e) {
            o2b.c(TAG, "failed to asyncCall and exception is %s", e.toString());
        }
    }

    private boolean checkEponaPermission(Request request) {
        if (request == null || bz6.e() == null) {
            o2b.c(TAG, "Request is null.", new Object[0]);
            return true;
        }
        String packageName = bz6.e().getPackageName();
        return mde.a().d(request.getComponentName(), request.getActionName(), packageName);
    }

    private boolean dispatcherProviderExist() {
        Context contextF = bz6.f();
        return (contextF == null || contextF.getPackageManager().resolveContentProvider("com.heytap.appplatform.dispatcher", 131072) == null) ? false : true;
    }

    public static RemoteTransfer getInstance() {
        if (sInstance == null) {
            synchronized (RemoteTransfer.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new RemoteTransfer();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.heytap.epona.IRemoteTransfer
    public void asyncCall(Request request, final ITransferCallback iTransferCallback) throws RemoteException {
        if (!mde.a().c() || checkEponaPermission(request)) {
            bz6.j(request).c(new zn2() { // from class: com.oplus.aiunit.vision.cwg
                @Override // com.oplus.aiunit.vision.zn2
                public final void onReceive(Response response) {
                    RemoteTransfer.b(iTransferCallback, response);
                }
            });
            return;
        }
        o2b.c(TAG, "Epona Authentication failed, request : " + request.toString(), new Object[0]);
        iTransferCallback.onReceive(Response.errorResponse("Epona Authentication failed, request : " + request.toString()));
    }

    @Override // com.heytap.epona.IRemoteTransfer
    public Response call(Request request) throws RemoteException {
        if (!mde.a().c() || checkEponaPermission(request)) {
            return bz6.j(request).d();
        }
        o2b.c(TAG, "Epona Authentication failed, request : " + request.toString(), new Object[0]);
        return Response.errorResponse("Epona Authentication failed, request : " + request.toString());
    }

    public IRemoteTransfer findRemoteTransfer(final String str) {
        IBinder binder = null;
        if (!dispatcherProviderExist()) {
            o2b.b(TAG, "DispatcherProvider is not exist", new Object[0]);
            return null;
        }
        IRemoteTransfer iRemoteTransfer = this.mTransferCache.get(str);
        if (iRemoteTransfer == null) {
            Context contextF = bz6.f();
            if (APP_PLATFORM_PACKAGE_NAME.equals(contextF.getPackageName())) {
                binder = db6.c().b(str);
            } else {
                new Bundle().putString("com.heytap.epona.Dispatcher.TRANSFER_KEY", str);
                Bundle bundleA = q3f.a(contextF, str);
                if (bundleA != null) {
                    binder = bundleA.getBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE");
                } else {
                    o2b.c(TAG, "Find remote transfer bundle null.", new Object[0]);
                }
            }
            if (binder != null) {
                IRemoteTransfer iRemoteTransferAsInterface = IRemoteTransfer.Stub.asInterface(binder);
                this.mTransferCache.put(str, iRemoteTransferAsInterface);
                try {
                    binder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.oplus.aiunit.vision.dwg
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            this.a.mTransferCache.remove(str);
                        }
                    }, 0);
                } catch (RemoteException e) {
                    o2b.f(TAG, e.toString(), new Object[0]);
                }
                return iRemoteTransferAsInterface;
            }
            o2b.c(TAG, "Get remote binder null. ComponentName : %s", str);
        }
        return iRemoteTransfer;
    }

    @Override // com.heytap.epona.IRemoteTransfer.Stub, android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        try {
            return super.onTransact(i, parcel, parcel2, i2);
        } catch (RuntimeException e) {
            o2b.c(TAG, "onTransact Exception: " + e.toString(), new Object[0]);
            throw e;
        }
    }

    public void registerToRemote(String str, String str2) {
        boolean zD;
        if (!dispatcherProviderExist()) {
            o2b.b(TAG, "DispatcherProvider is not exist", new Object[0]);
            return;
        }
        Context contextF = bz6.f();
        if (APP_PLATFORM_PACKAGE_NAME.equals(contextF.getPackageName())) {
            zD = db6.c().d(str, this, APP_PLATFORM_PACKAGE_NAME);
        } else {
            Bundle bundle = new Bundle();
            bundle.putString("com.heytap.epona.Dispatcher.TRANSFER_KEY", str);
            bundle.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", this);
            zD = contextF.getContentResolver().call("com.heytap.appplatform.dispatcher", "com.heytap.epona.Dispatcher.REGISTER_TRANSFER", (String) null, bundle).getBoolean("REGISTER_TRANSFER_RESULT");
        }
        if (zD) {
            return;
        }
        o2b.f(TAG, "Register " + str + "==>" + str2 + " failed for \"" + str + "\" is already registered", new Object[0]);
    }

    public String remoteSnapshot() {
        Bundle bundleCall;
        if (dispatcherProviderExist() && (bundleCall = bz6.f().getContentResolver().call("com.heytap.appplatform.dispatcher", "com.heytap.epona.Dispatcher.REMOTE_SNAPSHOT", (String) null, (Bundle) null)) != null) {
            return bundleCall.getString("REMOTE_SNAPSHOT");
        }
        return null;
    }
}
