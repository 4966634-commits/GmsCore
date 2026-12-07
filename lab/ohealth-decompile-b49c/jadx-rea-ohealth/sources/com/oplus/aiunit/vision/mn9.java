package com.oplus.aiunit.vision;

import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class mn9 implements Interceptor {
    public static final Charset a = Charset.forName("UTF-8");

    public static boolean b(l22 l22Var) throws EOFException {
        try {
            l22 l22Var2 = new l22();
            l22Var.l0(l22Var2, 0L, l22Var.getSize() < 64 ? l22Var.getSize() : 64L);
            for (int i = 0; i < 16; i++) {
                if (l22Var2.c0()) {
                    return true;
                }
                int iW0 = l22Var2.w0();
                if (Character.isISOControl(iW0) && !Character.isWhitespace(iW0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            f2b.g("HttpResponseInterceptor", "isPlaintext occur EOFException");
            return false;
        }
    }

    public final boolean a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase(ServiceNodeBundleKeys.IDENTITY)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response intercept(Interceptor.Chain chain) throws IOException {
        String strX;
        int iOptInt;
        Response responseProceed = chain.proceed(chain.request());
        ResponseBody responseBodyBody = responseProceed.body();
        long j = responseBodyBody.getContentLength();
        if (HttpHeaders.hasBody(responseProceed) && !a(responseProceed.headers())) {
            y22 y22Var = responseBodyBody.getBodySource();
            y22Var.request(Long.MAX_VALUE);
            l22 buffer = y22Var.getBuffer();
            Charset charset = a;
            MediaType mediaType = responseBodyBody.get$contentType();
            if (mediaType != null) {
                try {
                    charset = mediaType.charset(charset);
                    if (b(buffer) && j != 0) {
                        strX = buffer.clone().x(charset);
                        f2b.c("HttpResponseInterceptor", "result :" + strX);
                        try {
                            iOptInt = new JSONObject(strX).optInt("errorCode");
                        } catch (JSONException e) {
                            f2b.g("HttpResponseInterceptor", "json parse error " + e.getMessage());
                            f2b.g("HttpResponseInterceptor", "json parse error result: " + strX);
                            iOptInt = 0;
                        }
                        if (iOptInt != 10102 || iOptInt == 22300) {
                            f2b.o("HttpResponseInterceptor", "time zone error");
                            tn9.g().h();
                        } else if (iOptInt == 10101) {
                            f2b.o("HttpResponseInterceptor", "token invalid,token intercept begin");
                            vn9.a();
                        }
                    }
                } catch (UnsupportedCharsetException unused) {
                }
            } else if (b(buffer)) {
                strX = buffer.clone().x(charset);
                f2b.c("HttpResponseInterceptor", "result :" + strX);
                iOptInt = new JSONObject(strX).optInt("errorCode");
                if (iOptInt != 10102) {
                    f2b.o("HttpResponseInterceptor", "time zone error");
                    tn9.g().h();
                }
            }
        }
        return responseProceed;
    }
}
