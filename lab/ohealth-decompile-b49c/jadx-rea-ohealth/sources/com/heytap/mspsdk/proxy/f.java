package com.heytap.mspsdk.proxy;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspProxyException;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.hk3;
import com.oplus.aiunit.vision.hu9;
import com.oplus.aiunit.vision.iu9;
import com.oplus.aiunit.vision.jkm;
import com.oplus.aiunit.vision.nk3;
import com.oplus.aiunit.vision.ok3;
import com.oplus.aiunit.vision.p2i;
import java.util.List;

/* loaded from: classes9.dex */
public class f implements com.heytap.mspsdk.interceptor.b<e, Object>, p2i {
    public com.heytap.mspsdk.core.b a;
    public final d b;

    public f(d dVar) {
        this.b = dVar;
    }

    @Override // com.heytap.mspsdk.interceptor.b
    public Object a(com.heytap.mspsdk.interceptor.a<e, Object> aVar) {
        Object objI;
        Object objA;
        e eVarRequest = aVar.request();
        this.a = eVarRequest.d;
        Object obj = eVarRequest.a;
        Class cls = obj instanceof Class ? (Class) obj : null;
        if (cls == null || !cls.isInterface()) {
            throw new MspSdkException(2007, MspSdkCode.EXCEPTION_MSG_2007_INTERFACE_ERROR);
        }
        hu9 hu9Var = (hu9) eVarRequest.b.getAnnotation(hu9.class);
        if (hu9Var == null) {
            throw new MspSdkException(2008, MspSdkCode.EXCEPTION_MSG_2008_METHOD_NO_ANNOTATION);
        }
        iu9 iu9VarB = this.b.b(this.a, eVarRequest.a());
        try {
            if (iu9VarB instanceof hk3) {
                ((hk3) iu9VarB).i(hu9Var.methodId(), eVarRequest.c);
                return null;
            }
            Class<?> returnType = eVarRequest.b.getReturnType();
            if (iu9VarB instanceof nk3) {
                nk3 nk3Var = (nk3) iu9VarB;
                nk3Var.m(this);
                objI = nk3Var.i(hu9Var.methodId(), eVarRequest.c);
            } else if (iu9VarB instanceof ok3) {
                ok3 ok3Var = (ok3) iu9VarB;
                ok3Var.m(this);
                objI = ok3Var.i(hu9Var.methodId(), eVarRequest.c);
            } else {
                objI = null;
            }
            if (returnType == Void.TYPE) {
                return null;
            }
            return (returnType.isPrimitive() && objI == null && (objA = com.heytap.mspsdk.util.e.a(returnType)) != null) ? objA : objI;
        } catch (IPCBridgeException e) {
            throw new MspProxyException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.p2i
    public jkm b(Context context, List<jkm> list) {
        if (list != null && !list.isEmpty()) {
            for (jkm jkmVar : list) {
                if (TextUtils.equals(jkmVar.g(), this.a.h())) {
                    MspLog.iIgnore("PackageReplace", "filter target = " + jkmVar);
                    return jkmVar;
                }
            }
        }
        return null;
    }
}
