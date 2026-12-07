package com.oplus.epona.interceptors;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.epona.IRemoteTransfer;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.cod;
import com.oplus.aiunit.vision.ed9;
import com.oplus.aiunit.vision.s2b;
import com.oplus.aiunit.vision.y74;
import com.oplus.aiunit.vision.zea;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.IRemoteTransfer;
import com.oplus.epona.ITransferCallback;
import com.oplus.epona.Request;

/* loaded from: classes7.dex */
public class CompatIPCInterceptor implements zea {
    public final y74<Request, com.heytap.epona.Request> a = new cod();
    public final y74<Response, com.oplus.epona.Response> b = new ed9();

    @Override // com.oplus.aiunit.vision.zea
    public void a(zea.a aVar) throws RemoteException {
        String componentName = aVar.request().getComponentName();
        IBinder iBinderA = az6.m().a(componentName);
        if (iBinderA != null) {
            try {
                String interfaceDescriptor = iBinderA.getInterfaceDescriptor();
                String interfaceDescriptor2 = RemoteTransfer.getInstance().getInterfaceDescriptor();
                String interfaceDescriptor3 = com.oplus.epona.ipc.local.RemoteTransfer.getInstance().getInterfaceDescriptor();
                if (interfaceDescriptor2.equals(interfaceDescriptor)) {
                    c(aVar, IRemoteTransfer.Stub.asInterface(iBinderA));
                } else if (interfaceDescriptor3.equals(interfaceDescriptor)) {
                    d(aVar, IRemoteTransfer.Stub.asInterface(iBinderA));
                }
            } catch (RemoteException e) {
                String str = "failed to process binder for " + componentName;
                s2b.d("Epona->CompatIPCInterceptor", str + " " + e.getMessage(), new Object[0]);
                aVar.callback().onReceive(com.oplus.epona.Response.errorResponse(str));
            }
        }
    }

    public final void c(zea.a aVar, com.heytap.epona.IRemoteTransfer iRemoteTransfer) {
        final Call$Callback call$CallbackCallback = aVar.callback();
        com.heytap.epona.Request requestConvert = this.a.convert(aVar.request());
        try {
            if (aVar.b()) {
                iRemoteTransfer.asyncCall(requestConvert, new ITransferCallback.Stub() { // from class: com.oplus.epona.interceptors.CompatIPCInterceptor.1
                    @Override // com.heytap.epona.ITransferCallback
                    public void onReceive(Response response) {
                        call$CallbackCallback.onReceive((com.oplus.epona.Response) CompatIPCInterceptor.this.b.convert(response));
                    }
                });
            } else {
                call$CallbackCallback.onReceive(this.b.convert(iRemoteTransfer.call(requestConvert)));
            }
        } catch (RemoteException e) {
            s2b.d("Epona->CompatIPCInterceptor", "Failed to proceed to heytap, message: " + e.getMessage(), new Object[0]);
            call$CallbackCallback.onReceive(com.oplus.epona.Response.errorResponse("Failed to proceed to heytap, message: " + e.getMessage()));
        }
    }

    public final void d(zea.a aVar, com.oplus.epona.IRemoteTransfer iRemoteTransfer) {
        final Call$Callback call$CallbackCallback = aVar.callback();
        try {
            if (aVar.b()) {
                iRemoteTransfer.asyncCall(aVar.request(), new ITransferCallback.Stub() { // from class: com.oplus.epona.interceptors.CompatIPCInterceptor.2
                    @Override // com.oplus.epona.ITransferCallback
                    public void onReceive(com.oplus.epona.Response response) {
                        call$CallbackCallback.onReceive(response);
                    }
                });
            } else {
                call$CallbackCallback.onReceive(iRemoteTransfer.call(aVar.request()));
            }
        } catch (RemoteException e) {
            s2b.d("Epona->CompatIPCInterceptor", "Failed to proceed to oplus, message: " + e.getMessage(), new Object[0]);
            call$CallbackCallback.onReceive(com.oplus.epona.Response.errorResponse("Failed to proceed to oplus, message: " + e.getMessage()));
        }
    }
}
