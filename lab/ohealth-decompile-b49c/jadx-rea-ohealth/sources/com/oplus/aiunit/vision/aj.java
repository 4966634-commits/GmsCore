package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class aj extends m9 {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        zi ziVar = (zi) xa.a(request, zi.class);
        if (ziVar == null) {
            vb.b("AcIntercept.replaceHeader", "encryptAnno is null, return！");
            return chain.proceed(request);
        }
        String[] strArrFormHeaderKey = ziVar.formHeaderKey();
        String[] replacedHeaderKey = ziVar.toReplacedHeaderKey();
        if (strArrFormHeaderKey == null || replacedHeaderKey == null || strArrFormHeaderKey.length == 0 || replacedHeaderKey.length == 0 || strArrFormHeaderKey.length != replacedHeaderKey.length) {
            vb.b("AcIntercept.replaceHeader", "keyArray error return：");
            return chain.proceed(request);
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        for (int i = 0; i < strArrFormHeaderKey.length && i < replacedHeaderKey.length; i++) {
            if (TextUtils.isEmpty(request.header(strArrFormHeaderKey[i]))) {
                vb.b("AcIntercept.replaceHeader", "formHeaderKeyArray :" + i + " is null skip this header continue for while");
            } else {
                vb.b("AcIntercept.replaceHeader", "replace Header key:" + replacedHeaderKey[i] + ", from value:" + request.header(strArrFormHeaderKey[i]) + ", remove key:" + replacedHeaderKey[i]);
                builderNewBuilder.removeHeader(replacedHeaderKey[i]);
                builderNewBuilder.addHeader(replacedHeaderKey[i], request.header(strArrFormHeaderKey[i]));
                builderNewBuilder.removeHeader(strArrFormHeaderKey[i]);
            }
        }
        vb.b("AcIntercept.replaceHeader", "replace Header and continue request！");
        return chain.proceed(builderNewBuilder.build());
    }
}
