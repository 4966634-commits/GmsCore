package com.heytap.mspsdk.proxy;

import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes9.dex */
public class h implements com.heytap.mspsdk.interceptor.b<e, Object> {
    public static <T extends Throwable> T d(Throwable th) throws Throwable {
        throw th;
    }

    @Override // com.heytap.mspsdk.interceptor.b
    public Object a(com.heytap.mspsdk.interceptor.a<e, Object> aVar) {
        return b(aVar.request());
    }

    public final Object b(e eVar) {
        eVar.c("realCallStart");
        return c(eVar.a, eVar.b, eVar.c, eVar.e);
    }

    public final Object c(Object obj, Method method, Object[] objArr, com.heytap.mspsdk.event.a aVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int length;
        if (objArr == null) {
            length = -1;
        } else {
            try {
                length = objArr.length;
            } catch (IllegalAccessException e) {
                throw new MspSdkException(MspSdkCode.CODE_REFLECT_EXCEPTION, "reflect exception:" + e.getMessage());
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                aVar.m();
                if (cause != null) {
                    throw new MspProxyException(cause);
                }
                throw ((RuntimeException) d(e2));
            }
        }
        MspLog.iIgnore("RealIPCInterceptor", "before invoke [" + obj.getClass().getSimpleName() + "#" + method.getName() + "], len(args) = " + length + ", thread name = " + Thread.currentThread().getName());
        aVar.n();
        Object objInvoke = method.invoke(obj, objArr);
        aVar.j();
        aVar.l();
        MspLog.iIgnore("RealIPCInterceptor", "after invoke [" + obj.getClass().getSimpleName() + "#" + method.getName() + "]");
        return objInvoke;
    }
}
