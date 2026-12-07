package com.oplus.accountsdk.open.core.interceptor;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.m9;
import com.oplus.aiunit.vision.q9;
import com.oplus.aiunit.vision.z9;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class AcOpenTokenInvalidInterceptor extends m9 {
    public final Context a;

    public AcOpenTokenInvalidInterceptor(Context context) {
        this.a = context;
    }

    public static boolean b(int i) {
        return 3040 == i || 3041 == i || 4046 == i || 1117001 == i || 3031 == i || 4039 == i || 4040 == i || 4043 == i || 4044 == i || 1012108 == i || 3005 == i || 3012 == i || 3018 == i || 4010000 == i;
    }

    public final void a(int i, String str, Request request) {
        String strHeader = request.header("X-App-TraceId");
        if (TextUtils.isEmpty(strHeader)) {
            AcLogUtil.w("AcOpenTokenInvalidInterceptor", "Error code detected: " + i + ", message: " + str + ", traceId not found in header");
            strHeader = "";
        } else {
            AcLogUtil.w("AcOpenTokenInvalidInterceptor", "Error code detected: " + i + ", message: " + str + ", traceId: " + strHeader);
        }
        boolean z = false;
        try {
            ld.q().s(this.a, strHeader);
            z = true;
            AcLogUtil.i("AcOpenTokenInvalidInterceptor", "Successfully handled error code: " + i + ", traceId: " + strHeader);
        } catch (Exception e) {
            AcLogUtil.e("AcOpenTokenInvalidInterceptor", "Failed to handle error code: " + i + ", traceId: " + strHeader, e);
            if (z) {
                return;
            }
            AcLogUtil.e("AcOpenTokenInvalidInterceptor", "Partial failure - cleanAccount: " + z);
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        int i;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        if (responseProceed.isSuccessful() && responseProceed.body() != null) {
            try {
                q9 q9VarPreParseResponse = preParseResponse(responseProceed, new TypeToken<q9<Object, Object>>() { // from class: com.oplus.accountsdk.open.core.interceptor.AcOpenTokenInvalidInterceptor.1
                }.getType());
                if (q9VarPreParseResponse != null && (i = q9VarPreParseResponse.b) != 200 && b(i)) {
                    z9<E> z9Var = q9VarPreParseResponse.a;
                    a(q9VarPreParseResponse.b, z9Var != 0 ? z9Var.b : "", request);
                    return responseProceed;
                }
            } catch (Exception e) {
                AcLogUtil.e("AcOpenTokenInvalidInterceptor", "Parse response failed: " + e.getMessage());
            }
        }
        return responseProceed;
    }
}
