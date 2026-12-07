package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zea;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;

/* loaded from: classes7.dex */
public class lo2 implements zea {
    public static /* synthetic */ void b(String str, String str2, String str3, Call$Callback call$Callback, Response response) {
        s2b.c("Epona->CallComponentInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", str, str2, str3, response);
        call$Callback.onReceive(response);
    }

    @Override // com.oplus.aiunit.vision.zea
    public void a(zea.a aVar) {
        Request request = aVar.request();
        final String componentName = request.getComponentName();
        final String actionName = request.getActionName();
        ym6 ym6VarE = az6.e(componentName);
        if (ym6VarE == null) {
            aVar.a();
            return;
        }
        final String callerPackageName = request.getCallerPackageName();
        final Call$Callback call$CallbackCallback = aVar.callback();
        if (aVar.b()) {
            ym6VarE.b(request, new Call$Callback() { // from class: com.oplus.aiunit.vision.jo2
                @Override // com.oplus.epona.Call$Callback
                public final void onReceive(Response response) {
                    lo2.b(callerPackageName, componentName, actionName, call$CallbackCallback, response);
                }
            });
            return;
        }
        Response responseA = ym6VarE.a(request);
        s2b.c("Epona->CallComponentInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName, actionName, responseA);
        call$CallbackCallback.onReceive(responseA);
    }
}
