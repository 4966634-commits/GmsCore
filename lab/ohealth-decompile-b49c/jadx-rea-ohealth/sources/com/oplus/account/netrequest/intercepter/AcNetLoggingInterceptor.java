package com.oplus.account.netrequest.intercepter;

import androidx.annotation.NonNull;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.y22;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;

/* loaded from: classes4.dex */
public class AcNetLoggingInterceptor implements Interceptor {
    public static final Charset d = StandardCharsets.UTF_8;
    public final a a;
    public volatile Level b = Level.NONE;
    public volatile LevelBody c = LevelBody.ALL;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public enum LevelBody {
        ALL,
        REQUEST,
        RESPONSE
    }

    public interface a {
        void log(String str);
    }

    public AcNetLoggingInterceptor(a aVar) {
        this.a = aVar;
    }

    public static boolean b(l22 l22Var) {
        try {
            l22 l22Var2 = new l22();
            long size = 64;
            if (l22Var.getSize() < size) {
                size = l22Var.getSize();
            }
            l22Var.l0(l22Var2, 0L, size);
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
            return false;
        }
    }

    public final boolean a(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || ServiceNodeBundleKeys.IDENTITY.equalsIgnoreCase(str)) ? false : true;
    }

    public final void c(RequestBody requestBody, Request request) throws IOException {
        l22 l22Var = new l22();
        requestBody.writeTo(l22Var);
        Charset charset = d;
        MediaType contentType = requestBody.getContentType();
        if (contentType != null) {
            charset = contentType.charset(charset);
        }
        this.a.log("");
        if (!b(l22Var)) {
            this.a.log("--> END " + request.method() + " (binary " + requestBody.getUploadSize() + "-byte body omitted)");
            return;
        }
        this.a.log(l22Var.x(charset));
        this.a.log("--> END " + request.method() + " (" + requestBody.getUploadSize() + "-byte body)");
    }

    public final void d(boolean z, RequestBody requestBody, Request request, boolean z2) throws IOException {
        if (z) {
            if (requestBody.getContentType() != null) {
                this.a.log("Content-Type: " + requestBody.getContentType());
            }
            if (requestBody.getUploadSize() != -1) {
                this.a.log("Content-Length: " + requestBody.getUploadSize());
            }
        }
        Headers headers = request.headers();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (!FileSyncModel.ContentTypeHeader.equalsIgnoreCase(strName) && !"Content-Length".equalsIgnoreCase(strName)) {
                this.a.log(strName + ": " + headers.value(i));
            }
        }
        if (!z2 || !z || this.c == LevelBody.RESPONSE) {
            this.a.log("--> END " + request.method());
            return;
        }
        if (!a(request.headers())) {
            c(requestBody, request);
            return;
        }
        this.a.log("--> END " + request.method() + " (encoded body omitted)");
    }

    public final void e(Response response, ResponseBody responseBody, boolean z, long j) throws IOException {
        Headers headers = response.headers();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            this.a.log(headers.name(i) + ": " + headers.value(i));
        }
        if (!z || !HttpHeaders.hasBody(response) || this.c == LevelBody.REQUEST) {
            this.a.log("<-- END HTTP");
            return;
        }
        if (a(response.headers())) {
            this.a.log("<-- END HTTP (encoded body omitted)");
            return;
        }
        y22 y22Var = responseBody.getBodySource();
        y22Var.request(Long.MAX_VALUE);
        l22 l22VarB = y22Var.getBufferField();
        Charset charset = d;
        MediaType mediaType = responseBody.get$contentType();
        if (mediaType != null) {
            charset = mediaType.charset(charset);
        }
        if (!b(l22VarB)) {
            this.a.log("");
            this.a.log("<-- END HTTP (binary " + l22VarB.getSize() + "-byte body omitted)");
            return;
        }
        if (j != 0) {
            this.a.log("");
            this.a.log(l22VarB.clone().x(charset));
        }
        this.a.log("<-- END HTTP (" + l22VarB.getSize() + "-byte body)");
    }

    public AcNetLoggingInterceptor f(@NonNull Level level) {
        this.b = level;
        return this;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(Interceptor.Chain chain) throws Exception {
        String str;
        String str2;
        String str3;
        Level level = this.b;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        boolean z = level == Level.BODY;
        boolean z2 = z || level == Level.HEADERS;
        RequestBody requestBodyBody = request.body();
        boolean z3 = requestBodyBody != null;
        Connection connection = chain.connection();
        StringBuilder sb = new StringBuilder();
        sb.append("--> ");
        sb.append(request.method());
        sb.append(' ');
        sb.append(request.url());
        String str4 = "";
        if (connection != null) {
            str = " " + connection.protocol();
        } else {
            str = "";
        }
        sb.append(str);
        String string = sb.toString();
        if (!z2 && z3) {
            string = string + " (" + requestBodyBody.getUploadSize() + "-byte body)";
        }
        this.a.log(string);
        if (z2) {
            d(z3, requestBodyBody, request, z);
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            long j = responseBodyBody.getContentLength();
            if (j != -1) {
                str2 = j + "-byte";
            } else {
                str2 = "unknown-length";
            }
            a aVar = this.a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("<-- ");
            sb2.append(responseProceed.code());
            if (responseProceed.message().isEmpty()) {
                str3 = "";
            } else {
                str3 = ' ' + responseProceed.message();
            }
            sb2.append(str3);
            sb2.append(' ');
            sb2.append(responseProceed.request().url());
            sb2.append(" (");
            sb2.append(millis);
            sb2.append("ms");
            if (!z2) {
                str4 = Consistents.SPLIT_DOS + str2 + " body";
            }
            sb2.append(str4);
            sb2.append(')');
            aVar.log(sb2.toString());
            if (!z2) {
                return responseProceed;
            }
            e(responseProceed, responseBodyBody, z, j);
            return responseProceed;
        } catch (Exception e) {
            this.a.log("<-- HTTP FAILED: " + e);
            throw e;
        }
    }
}
