package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g3h;
import com.oplus.aiunit.vision.tq8;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* loaded from: classes10.dex */
public abstract class td1 {
    public g3h a;
    public OkHttpClient b;

    public td1() {
        i();
        j();
    }

    public abstract String b();

    public long c() {
        return 20L;
    }

    public abstract List<Interceptor> d();

    public OkHttpClient e() {
        f2b.o("BaseRetrofitProducer", "getOkHttpClient ");
        return this.b;
    }

    public long f() {
        return 20L;
    }

    public g3h g() {
        f2b.c("BaseRetrofitProducer", "getRetrofit url=" + this.a.a());
        return this.a;
    }

    public long h() {
        return 20L;
    }

    public final void i() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.oplus.aiunit.vision.rd1
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                f2b.u("Retrofit", str);
            }
        });
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        List<Interceptor> listD = d();
        if (listD != null) {
            Iterator<Interceptor> it = listD.iterator();
            while (it.hasNext()) {
                builder.addInterceptor(it.next());
            }
        }
        if (k()) {
            builder.addInterceptor(new tq8(new tq8.b() { // from class: com.oplus.aiunit.vision.sd1
                @Override // com.oplus.aiunit.vision.tq8.b
                public final boolean a(String str) {
                    return this.a.l(str);
                }
            }));
        }
        OkHttpClient.Builder builderRetryOnConnectionFailure = builder.addInterceptor(httpLoggingInterceptor).addInterceptor(new mn9()).retryOnConnectionFailure(true);
        long jC = c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderRetryOnConnectionFailure.connectTimeout(jC, timeUnit).writeTimeout(h(), timeUnit).readTimeout(f(), timeUnit);
        this.b = builder.build();
    }

    public final void j() {
        this.a = new g3h.b().c(b()).g(this.b).a(ueh.e()).b(kk8.a()).e();
    }

    public boolean k() {
        return true;
    }

    public boolean l(String str) {
        return true;
    }
}
