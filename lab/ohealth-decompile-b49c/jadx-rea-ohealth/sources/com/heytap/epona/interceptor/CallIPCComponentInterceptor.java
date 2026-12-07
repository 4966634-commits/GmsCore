package com.heytap.epona.interceptor;

import android.os.RemoteException;
import com.heytap.epona.IRemoteTransfer;
import com.heytap.epona.ITransferCallback;
import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.o2b;
import com.oplus.aiunit.vision.wea;
import com.oplus.aiunit.vision.zn2;

/* loaded from: classes8.dex */
public class CallIPCComponentInterceptor implements wea {
    @Override // com.oplus.aiunit.vision.wea
    public void a(wea.a aVar) {
        final Request request = aVar.request();
        IRemoteTransfer iRemoteTransferFindRemoteTransfer = RemoteTransfer.getInstance().findRemoteTransfer(request.getComponentName());
        if (iRemoteTransferFindRemoteTransfer == null) {
            aVar.a();
            return;
        }
        final zn2 zn2VarCallback = aVar.callback();
        try {
            if (aVar.b()) {
                iRemoteTransferFindRemoteTransfer.asyncCall(request, new ITransferCallback.Stub() { // from class: com.heytap.epona.interceptor.CallIPCComponentInterceptor.1
                    @Override // com.heytap.epona.ITransferCallback
                    public void onReceive(Response response) throws RemoteException {
                        o2b.b("CallIPCComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
                        zn2VarCallback.onReceive(response);
                    }
                });
                return;
            }
            Response responseCall = iRemoteTransferFindRemoteTransfer.call(request);
            o2b.b("CallIPCComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), responseCall);
            zn2VarCallback.onReceive(responseCall);
        } catch (RemoteException e) {
            o2b.c("CallIPCComponentInterceptor", "fail to call %s#%s and exception is %s", request.getComponentName(), request.getActionName(), e.toString());
            zn2VarCallback.onReceive(Response.defaultErrorResponse());
        }
    }
}
