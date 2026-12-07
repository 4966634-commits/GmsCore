package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.wea;

/* loaded from: classes8.dex */
public class mo2 implements wea {
    public static /* synthetic */ void b(Request request, zn2 zn2Var, Response response) {
        o2b.b("CallComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
        zn2Var.onReceive(response);
    }

    @Override // com.oplus.aiunit.vision.wea
    public void a(wea.a aVar) {
        final Request request = aVar.request();
        zm6 zm6VarC = bz6.c(request.getComponentName());
        if (zm6VarC == null) {
            aVar.a();
            return;
        }
        final zn2 zn2VarCallback = aVar.callback();
        if (aVar.b()) {
            zm6VarC.b(request, new zn2() { // from class: com.oplus.aiunit.vision.ko2
                @Override // com.oplus.aiunit.vision.zn2
                public final void onReceive(Response response) {
                    mo2.b(request, zn2VarCallback, response);
                }
            });
            return;
        }
        Response responseA = zm6VarC.a(request);
        o2b.b("CallComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), responseA);
        zn2VarCallback.onReceive(responseA);
    }
}
