package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes11.dex */
public abstract class t9 extends m9 {
    public final MediaType a = MediaType.parse("application/json; charset=UTF-8");
    public Gson b = new Gson();

    public Response a(Request request, Object obj, int i) {
        return new Response.Builder().body(ResponseBody.create(this.a, this.b.toJson(obj))).request(request).protocol(Protocol.HTTP_1_1).code(i).message("").build();
    }

    public AcOpenCoreSourceInfo b(Request request) {
        Headers headers = request.headers();
        String str = headers.get("X-Biz-TraceId");
        String str2 = headers.get("X-App-TraceId");
        String str3 = headers.get(AcBaseConstants.a.b);
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return new AcOpenCoreSourceInfo(str3, str, str2);
    }

    public boolean c(Request request, String str) {
        zi ziVar = (zi) xa.a(request, zi.class);
        if (ziVar == null) {
            vb.b(str, "replaceHeader anno null return false!");
            return false;
        }
        String[] strArrFormHeaderKey = ziVar.formHeaderKey();
        String[] replacedHeaderKey = ziVar.toReplacedHeaderKey();
        if (strArrFormHeaderKey == null || replacedHeaderKey == null || strArrFormHeaderKey.length == 0 || replacedHeaderKey.length == 0 || strArrFormHeaderKey.length != replacedHeaderKey.length) {
            vb.b(str, "keyArray error return false!");
            return false;
        }
        for (int i = 0; i < replacedHeaderKey.length; i++) {
            vb.b(str, "in for-while keyArray item: " + replacedHeaderKey[i]);
            if ("X-Token".equalsIgnoreCase(replacedHeaderKey[i]) && !TextUtils.isEmpty(request.header(strArrFormHeaderKey[i]))) {
                vb.b(str, "checked replace token in Header return true!");
                return true;
            }
        }
        return false;
    }

    public AcSdkNetResponse<Object, Object> d(Response response, Type type) {
        if (response == null || response.body() == null) {
            return null;
        }
        try {
            y22 source = response.body().getSource();
            source.request(Long.MAX_VALUE);
            l22 bufferField = source.getBufferField();
            return (AcSdkNetResponse) this.b.fromJson(bufferField.clone().x(StandardCharsets.UTF_8), type);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
