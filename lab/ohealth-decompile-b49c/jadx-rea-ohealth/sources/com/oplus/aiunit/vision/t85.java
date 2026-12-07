package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t85 implements Interceptor {
    public static final Charset a = StandardCharsets.UTF_8;

    private Object a(String str) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return new JSONObject(str);
            } catch (JSONException unused) {
                return new JSONArray(str);
            }
        } catch (JSONException unused2) {
            return str;
        }
    }

    private String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        f2b.c("DecryptInterceptor", "decrypt content=" + str + " password=" + str2);
        try {
            String strA = tv.a(str2, str);
            f2b.c("DecryptInterceptor", "decrypt | decryptData=" + strA);
            return strA;
        } catch (Exception e) {
            f2b.h("DecryptInterceptor", "decrypt | e=" + e.getMessage(), e);
            return str;
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws JSONException, IOException {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        ResponseBody responseBodyBody = responseProceed.body();
        boolean zHasBody = HttpHeaders.hasBody(responseProceed);
        if (!zHasBody) {
            f2b.c("DecryptInterceptor", "intercept | hasBody=" + zHasBody);
            return responseProceed;
        }
        Charset charset = a;
        MediaType mediaTypeContentType = responseBodyBody.get$contentType();
        if (mediaTypeContentType != null) {
            try {
                charset = mediaTypeContentType.charset(charset);
            } catch (UnsupportedCharsetException unused) {
                f2b.c("DecryptInterceptor", "intercept | Couldn't decode the response body");
                return responseProceed;
            }
        }
        y22 y22VarSource = responseBodyBody.getSource();
        y22VarSource.request(Long.MAX_VALUE);
        String strX = y22VarSource.getBuffer().clone().x(charset);
        String url = request.url().getUrl();
        long jContentLength = responseBodyBody.getContentLength();
        boolean zIsSuccessful = responseProceed.isSuccessful();
        boolean z = mediaTypeContentType != null && mediaTypeContentType.type().toLowerCase().equals("multipart");
        f2b.c("DecryptInterceptor", "intercept str=" + strX + " thread=" + Thread.currentThread().getName() + " url=" + url + " isMultipart=" + z + " successful=" + zIsSuccessful + " hasBody=" + zHasBody + " contentLength=" + jContentLength);
        if (jContentLength != 0 && zIsSuccessful) {
            boolean z2 = !z;
            if (z) {
                f2b.c("DecryptInterceptor", "intercept | needDecrypt=" + z2);
                return responseProceed;
            }
            try {
                JSONObject jSONObject = new JSONObject(strX);
                f2b.c("DecryptInterceptor", "intercept | errorCode=" + jSONObject.getInt("errorCode"));
                String string = jSONObject.getString(TtmlNode.TAG_BODY);
                if (!TextUtils.isEmpty(string) && !AbstractJsonLexerKt.NULL.equals(string)) {
                    String strB = b(string, tka.e());
                    Object objA = a(strB);
                    jSONObject.put(TtmlNode.TAG_BODY, objA);
                    String string2 = jSONObject.toString();
                    f2b.c("DecryptInterceptor", "interceptor | bodyStr=" + string2 + " bodyString=" + strB + " convertBodyObj=" + objA);
                    return responseProceed.newBuilder().body(ResponseBody.create(mediaTypeContentType, string2)).build();
                }
            } catch (JSONException e) {
                f2b.h("DecryptInterceptor", "interceptor e =" + e.getMessage(), e);
            }
        }
        return responseProceed;
    }
}
