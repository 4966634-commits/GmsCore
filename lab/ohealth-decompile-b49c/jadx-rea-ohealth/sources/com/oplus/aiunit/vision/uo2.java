package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zea;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Request;
import com.oplus.epona.Response;
import com.oplus.epona.provider.ProviderInfo;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class uo2 implements zea {
    public static /* synthetic */ void b(String str, String str2, String str3, Call$Callback call$Callback, Response response) {
        s2b.c("Epona->CallProviderInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", str, str2, str3, response);
        call$Callback.onReceive(response);
    }

    @Override // com.oplus.aiunit.vision.zea
    public void a(zea.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Response responseErrorResponse;
        Request request = aVar.request();
        final String componentName = request.getComponentName();
        final String callerPackageName = request.getCallerPackageName();
        ProviderInfo providerInfoF = az6.f(componentName);
        if (providerInfoF == null) {
            aVar.a();
            return;
        }
        final Call$Callback call$CallbackCallback = aVar.callback();
        try {
            final String actionName = request.getActionName();
            if (aVar.b()) {
                providerInfoF.getMethod(actionName).invoke(null, request, new Call$Callback() { // from class: com.oplus.aiunit.vision.so2
                    @Override // com.oplus.epona.Call$Callback
                    public final void onReceive(Response response) {
                        uo2.b(callerPackageName, componentName, actionName, call$CallbackCallback, response);
                    }
                });
                return;
            }
            Response response = (Response) providerInfoF.getMethod(actionName).invoke(null, request);
            s2b.c("Epona->CallProviderInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", callerPackageName, componentName, actionName, response);
            call$CallbackCallback.onReceive(response);
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                InvocationTargetException invocationTargetException = (InvocationTargetException) e;
                s2b.d("Epona->CallProviderInterceptor", "InvocationTargetException happened with component(%s) Exception: %s", componentName, invocationTargetException.getTargetException());
                responseErrorResponse = Response.errorResponse(String.format("InvocationTargetException happened with component(%s) Exception: %s", componentName, invocationTargetException.getTargetException()));
            } else {
                s2b.d("Epona->CallProviderInterceptor", "fail to run static provider with componentName(%s) cause: %s ", componentName, e.toString());
                responseErrorResponse = Response.errorResponse(String.format("fail to run static provider with componentName(%s) cause: %s ", componentName, e));
            }
            call$CallbackCallback.onReceive(responseErrorResponse);
        }
    }
}
