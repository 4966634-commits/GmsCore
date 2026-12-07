package com.oplus.aiunit.vision;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class ma extends m9 {

    public class a extends RequestBody {
        public final /* synthetic */ RequestBody a;

        public a(RequestBody requestBody) {
            this.a = requestBody;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentLength */
        public long getUploadSize() {
            return -1L;
        }

        @Override // okhttp3.RequestBody
        /* renamed from: contentType */
        public MediaType getContentType() {
            return this.a.getContentType();
        }

        @Override // okhttp3.RequestBody
        public void writeTo(x22 x22Var) throws IOException {
            x22 x22VarC = xed.c(new al8(x22Var));
            this.a.writeTo(x22VarC);
            x22VarC.close();
        }
    }

    public final RequestBody a(RequestBody requestBody) {
        return new a(requestBody);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Gzip", "ignore intercept!");
            return chain.proceed(request);
        }
        if (request.body() == null || request.header("Content-Encoding") != null) {
            vb.b("AcIntercept.Gzip", "not interceptor!");
            return chain.proceed(request);
        }
        long jContentLength = request.body().getUploadSize();
        Request requestBuild = request.newBuilder().header("Content-Encoding", "gzip").method(request.method(), a(request.body())).build();
        vb.b("AcIntercept.Gzip", "compressed, body size from " + jContentLength + " to " + requestBuild.body().getUploadSize());
        return chain.proceed(requestBuild);
    }
}
