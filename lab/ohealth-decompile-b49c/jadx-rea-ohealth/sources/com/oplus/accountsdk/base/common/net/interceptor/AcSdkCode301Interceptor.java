package com.oplus.accountsdk.base.common.net.interceptor;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.aa;
import com.oplus.aiunit.vision.lj;
import com.oplus.aiunit.vision.m9;
import com.oplus.aiunit.vision.q9;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.z9;
import java.io.IOException;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes11.dex */
public class AcSdkCode301Interceptor extends m9 {
    public Context a;
    public Gson b = new Gson();

    public AcSdkCode301Interceptor(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        q9 q9VarPreParseResponse;
        z9<E> z9Var;
        E e;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Code301", "ignore intercept!");
            return chain.proceed(request);
        }
        Response responseProceed = chain.proceed(request);
        if (responseProceed == null || 200 != responseProceed.code()) {
            StringBuilder sb = new StringBuilder();
            sb.append("response null or code: ");
            sb.append(responseProceed != null ? Integer.valueOf(responseProceed.code()) : "");
            sb.append(" return response!");
            vb.b("AcIntercept.Code301", sb.toString());
            return responseProceed;
        }
        try {
            q9VarPreParseResponse = preParseResponse(responseProceed, new TypeToken<q9<Object, aa>>() { // from class: com.oplus.accountsdk.base.common.net.interceptor.AcSdkCode301Interceptor.1
            }.getType());
        } catch (Exception e2) {
            vb.b("AcIntercept.Code301", "parse CommonResponse in 301 error:" + e2.getMessage());
            q9VarPreParseResponse = null;
        }
        if (q9VarPreParseResponse == null || (z9Var = q9VarPreParseResponse.a) == 0 || (e = z9Var.a) == 0 || 301 != q9VarPreParseResponse.b) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("response or error, errorData null return response! ");
            sb2.append(q9VarPreParseResponse != null ? Integer.valueOf(q9VarPreParseResponse.b) : "");
            vb.b("AcIntercept.Code301", sb2.toString());
            return responseProceed;
        }
        aa aaVar = (aa) e;
        if (aaVar == null) {
            vb.b("AcIntercept.Code301", "errorData parse failed return response: " + q9VarPreParseResponse.a.a);
            return responseProceed;
        }
        Map<String, String> map = aaVar.b;
        if (map == null || map.isEmpty()) {
            vb.b("AcIntercept.Code301", "domainConfigMap null or empty return response!");
            return responseProceed;
        }
        if (TextUtils.isEmpty(aaVar.a)) {
            vb.b("AcIntercept.Code301", "errorData301 empty return response!");
            return responseProceed;
        }
        String str = "" + request.url().scheme() + request.url().host();
        vb.b("AcIntercept.Code301", "redirect request go to update url by originUrl:" + str);
        lj.c().h(this.a, str, aaVar.a, aaVar.b);
        return chain.proceed(request);
    }
}
