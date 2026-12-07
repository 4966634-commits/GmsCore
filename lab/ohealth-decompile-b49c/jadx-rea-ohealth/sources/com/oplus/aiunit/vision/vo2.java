package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.wea;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public class vo2 implements wea {
    public static /* synthetic */ void b(Request request, zn2 zn2Var, Response response) {
        o2b.b("CallProviderInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
        zn2Var.onReceive(response);
    }

    @Override // com.oplus.aiunit.vision.wea
    public void a(wea.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        final Request request = aVar.request();
        String componentName = request.getComponentName();
        k3f k3fVarD = bz6.d(componentName);
        if (k3fVarD == null) {
            aVar.a();
            return;
        }
        final zn2 zn2VarCallback = aVar.callback();
        try {
            String actionName = request.getActionName();
            if (aVar.b()) {
                k3fVarD.a(actionName).invoke(null, request, new zn2() { // from class: com.oplus.aiunit.vision.to2
                    @Override // com.oplus.aiunit.vision.zn2
                    public final void onReceive(Response response) {
                        vo2.b(request, zn2VarCallback, response);
                    }
                });
                return;
            }
            Response response = (Response) k3fVarD.a(actionName).invoke(null, request);
            o2b.b("CallProviderInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
            zn2VarCallback.onReceive(response);
        } catch (Exception e) {
            o2b.c("CallProviderInterceptor", "fail to run static provider with componentName = %s and exception is %s", componentName, e.toString());
            zn2VarCallback.onReceive(Response.defaultErrorResponse());
        }
    }
}
