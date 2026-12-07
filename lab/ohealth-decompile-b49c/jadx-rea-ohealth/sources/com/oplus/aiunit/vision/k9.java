package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcAutoRetry;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class k9 extends m9 {
    public final boolean a(Exception exc) {
        return exc instanceof IOException;
    }

    public final Response b(Interceptor.Chain chain, Request request, AcAutoRetry acAutoRetry) throws Exception {
        boolean zA = true;
        Exception exc = null;
        for (int i = 1; zA && i <= acAutoRetry.maxRetryCount(); i++) {
            try {
                vb.b("AcIntercept.autoRetry", "before retry sleep, currRetryCount:" + i);
                Thread.sleep(acAutoRetry.retryInterval());
                vb.b("AcIntercept.autoRetry", "after retry sleep, currRetryCount:" + i);
                return chain.proceed(request);
            } catch (InterruptedException e) {
                vb.b("AcIntercept.autoRetry", "intercept retry interruptedException currRetryCount:" + i + " " + e.getMessage());
            } catch (Exception e2) {
                exc = e2;
                zA = this.a(exc);
                vb.b("AcIntercept.autoRetry", "intercept retry exception currRetryCount:" + i + ",isNeedRetry：" + zA + " " + exc.getMessage());
                if (!zA) {
                    throw exc;
                }
            }
        }
        if (!(exc instanceof IOException)) {
            return null;
        }
        vb.b("AcIntercept.autoRetry", "retry exceed max still exception:" + exc.getMessage());
        throw ((IOException) exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws Exception {
        Response responseProceed;
        boolean z;
        Request request = chain.request();
        AcAutoRetry acAutoRetry = (AcAutoRetry) xa.a(request, AcAutoRetry.class);
        if (acAutoRetry == null) {
            vb.b("AcIntercept.autoRetry", "not intercept! autoRetryAnno is null");
            return chain.proceed(request);
        }
        if (acAutoRetry.maxRetryCount() <= 0) {
            vb.b("AcIntercept.autoRetry", "not intercept! maxRetryCount is:" + acAutoRetry.maxRetryCount());
            return chain.proceed(request);
        }
        try {
            responseProceed = chain.proceed(request);
        } catch (Exception e) {
            e = e;
            responseProceed = null;
        }
        try {
        } catch (Exception e2) {
            e = e2;
            boolean zA = a(e);
            if (!zA) {
                throw e;
            }
            z = zA;
            if (z) {
            }
        }
        if (responseProceed.isSuccessful()) {
            return responseProceed;
        }
        z = false;
        if (z) {
            return responseProceed;
        }
        if (responseProceed != null) {
            responseProceed.close();
        }
        return b(chain, request, acAutoRetry);
    }
}
