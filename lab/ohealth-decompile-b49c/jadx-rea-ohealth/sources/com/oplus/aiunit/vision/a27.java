package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.nio.charset.Charset;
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
public class a27 implements Interceptor {
    public static final Charset a = Charset.forName("UTF-8");

    public final Object a(String str) {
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

    public final String b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        f2b.c("ExchangeKeyDecryptInterceptor", "decrypt content=" + str + " password=" + str2);
        try {
            String strA = tv.a(str2, str);
            f2b.c("ExchangeKeyDecryptInterceptor", "decrypt | decryptData=" + strA + "");
            return strA;
        } catch (Exception e) {
            f2b.g("ExchangeKeyDecryptInterceptor", e.getMessage());
            f2b.h("ExchangeKeyDecryptInterceptor", "intercpt | e=" + e.getMessage(), e);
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
            f2b.c("ExchangeKeyDecryptInterceptor", "intercept | hasBody=" + zHasBody);
            return responseProceed;
        }
        Charset charset = a;
        MediaType mediaType = responseBodyBody.get$contentType();
        if (mediaType != null) {
            try {
                charset = mediaType.charset(charset);
            } catch (UnsupportedCharsetException unused) {
                f2b.c("ExchangeKeyDecryptInterceptor", "intercept | Couldn't decode the response body");
                return responseProceed;
            }
        }
        y22 y22Var = responseBodyBody.get$this_asResponseBody();
        y22Var.request(Long.MAX_VALUE);
        String strX = y22Var.getBuffer().clone().x(charset);
        String url = request.url().getUrl();
        long j = responseBodyBody.get$contentLength();
        boolean zIsSuccessful = responseProceed.isSuccessful();
        boolean z = mediaType != null && mediaType.type().equalsIgnoreCase("multipart");
        f2b.c("ExchangeKeyDecryptInterceptor", "intercept str=" + strX + " thread=" + Thread.currentThread().getName() + " url=" + url + " isMultipart=" + z + " successful=" + zIsSuccessful + " hasBody=" + zHasBody + " contentLength=" + j);
        if (j != 0 && zIsSuccessful) {
            boolean z2 = !z;
            if (z) {
                f2b.c("ExchangeKeyDecryptInterceptor", "intercept | needDecrypt=" + z2);
                return responseProceed;
            }
            try {
                JSONObject jSONObject = new JSONObject(strX);
                String string = jSONObject.getString(TtmlNode.TAG_BODY);
                f2b.c("ExchangeKeyDecryptInterceptor", "intercept | errorCode=" + jSONObject.getInt("errorCode"));
                if (!TextUtils.isEmpty(string) && !AbstractJsonLexerKt.NULL.equals(string)) {
                    jSONObject.put(TtmlNode.TAG_BODY, a(b(string, String.valueOf(request.tag()))));
                    String string2 = jSONObject.toString();
                    f2b.c("ExchangeKeyDecryptInterceptor", "interceptor | bodyStr=" + string2);
                    return responseProceed.newBuilder().body(ResponseBody.create(mediaType, string2)).build();
                }
            } catch (JSONException e) {
                f2b.g("ExchangeKeyDecryptInterceptor", e.getMessage());
                f2b.h("ExchangeKeyDecryptInterceptor", "e =" + e.getMessage(), e);
            }
        }
        return responseProceed;
    }
}
