package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.account.netrequest.intercepter.AcCode301Interceptor;
import com.oplus.account.netrequest.intercepter.AcNetLoggingInterceptor;
import com.oplus.aiunit.vision.g3h;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* loaded from: classes4.dex */
public class fj {
    public Context a;
    public ub b;
    public List<Interceptor> c;
    public volatile g3h d;

    public class a implements AcNetLoggingInterceptor.a {
        public a() {
        }

        @Override // com.oplus.account.netrequest.intercepter.AcNetLoggingInterceptor.a
        public void log(String str) {
            vb.b("AcIntercept.Log", str);
        }
    }

    public class b implements X509TrustManager {
        public b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                vb.b("AcIntercept.RetrofitMgr", "Chain All Count:" + x509CertificateArr.length + ", Subject: " + x509Certificate.getSubjectDN().getName() + ", issuer: " + x509Certificate.getIssuerDN().getName() + ", not before Date: " + x509Certificate.getNotBefore() + ", not after Data: " + x509Certificate.getNotAfter());
                try {
                    x509Certificate.checkValidity();
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
                    trustManagerFactory.init((KeyStore) null);
                    for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                        ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, str);
                    }
                } catch (KeyStoreException e) {
                    vb.a("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e.getMessage());
                    throw new RuntimeException(e);
                } catch (NoSuchAlgorithmException e2) {
                    vb.a("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e2.getMessage());
                    throw new RuntimeException(e2);
                } catch (CertificateExpiredException unused) {
                    vb.b("AcIntercept.RetrofitMgr", "CertificateExpiredException!!!!!!!!!!!!!!");
                    throw new RuntimeException("CertificateExpiredException");
                } catch (CertificateNotYetValidException unused2) {
                    vb.b("AcIntercept.RetrofitMgr", "CertificateNotYetValidException!!!!!!!!!!!");
                    throw new RuntimeException("CertificateNotYetValidException");
                }
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public fj(Context context, List<Interceptor> list, ub ubVar) {
        this.a = context;
        this.c = list;
        this.b = ubVar;
    }

    public final OkHttpClient a() throws NoSuchAlgorithmException, KeyManagementException {
        ArrayList arrayList = new ArrayList();
        List<Interceptor> list = this.c;
        if (list != null && list.size() > 0) {
            arrayList.addAll(this.c);
        }
        Context context = this.a;
        ub ubVar = this.b;
        pa paVar = new pa(context, ubVar.a, ubVar.b);
        aj ajVar = new aj();
        new i9(this.a, this);
        dk dkVar = new dk();
        new AcCode301Interceptor(this.a);
        new bj();
        ck ckVar = new ck();
        k9 k9Var = new k9();
        AcNetLoggingInterceptor acNetLoggingInterceptor = new AcNetLoggingInterceptor(new a());
        acNetLoggingInterceptor.f(AcNetLoggingInterceptor.Level.BODY);
        p9 p9Var = new p9(this.a);
        dj djVar = new dj(this.a);
        ej ejVar = new ej();
        ma maVar = new ma();
        arrayList.add(paVar);
        arrayList.add(ajVar);
        arrayList.add(dkVar);
        arrayList.add(ckVar);
        arrayList.add(k9Var);
        arrayList.add(acNetLoggingInterceptor);
        arrayList.add(p9Var);
        arrayList.add(djVar);
        arrayList.add(ejVar);
        arrayList.add(maVar);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        ub ubVar2 = this.b;
        int i = ubVar2 != null ? ubVar2.d : 20;
        int i2 = ubVar2 != null ? ubVar2.e : 20;
        int i3 = ubVar2 != null ? ubVar2.f : 20;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(i, timeUnit);
        builder.writeTimeout(i2, timeUnit);
        builder.readTimeout(i3, timeUnit);
        try {
            TrustManager[] trustManagerArr = {new b()};
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            builder.sslSocketFactory(sSLContext.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builder.addInterceptor((Interceptor) it.next());
            }
            return builder.build();
        } catch (KeyManagementException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final g3h b() throws NoSuchAlgorithmException, KeyManagementException {
        OkHttpClient okHttpClientA = a();
        g3h.b bVar = new g3h.b();
        bVar.b(ja.a());
        bVar.c(this.b.c);
        bVar.g(okHttpClientA);
        return bVar.e();
    }

    public <T> T c(Class<T> cls) {
        g3h g3hVarB = this.d;
        if (g3hVarB == null) {
            synchronized (this) {
                if (g3hVarB == null) {
                    try {
                        g3hVarB = b();
                        this.d = g3hVarB;
                    } finally {
                    }
                }
            }
        }
        return (T) g3hVarB.c(cls);
    }
}
