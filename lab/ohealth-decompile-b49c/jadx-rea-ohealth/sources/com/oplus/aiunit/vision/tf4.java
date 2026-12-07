package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes2.dex */
public class tf4 implements X509TrustManager {
    public X509TrustManager a;
    public KeyStore c;
    public final boolean b = true;
    public Map<String, String> d = new ConcurrentHashMap();
    public Map<X509Certificate, String> e = new HashMap();
    public List<X509Certificate> f = new ArrayList();
    public AtomicBoolean g = new AtomicBoolean(false);
    public Object h = new Object();
    public ExecutorService i = Executors.newSingleThreadExecutor();

    public class a implements Runnable {
        public final /* synthetic */ X509Certificate[] i;

        public a(X509Certificate[] x509CertificateArr) {
            this.i = x509CertificateArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            tf4.this.b(this.i);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            System.currentTimeMillis();
            synchronized (tf4.this.h) {
                tf4 tf4Var = tf4.this;
                x13.b(tf4Var.c, tf4Var.f, tf4Var.e);
                tf4.this.g.set(true);
                tf4.this.h.notifyAll();
            }
        }
    }

    public tf4(X509TrustManager x509TrustManager) {
        this.a = x509TrustManager;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            this.c = keyStore;
            keyStore.load(null, null);
        } catch (Throwable th) {
            Log.w("CustomTrustManager", "CustomTrustManager failed : " + th.getMessage());
        }
        c();
    }

    public final void b(X509Certificate[] x509CertificateArr) {
        String strC = x13.c(x509CertificateArr[0]);
        if (TextUtils.isEmpty(strC) || !this.g.get() || this.d.containsKey(strC)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            String lowerCase = x509Certificate.getIssuerDN().getName().toLowerCase();
            Iterator<X509Certificate> it = this.e.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    X509Certificate next = it.next();
                    if (lowerCase.equals(next.getSubjectDN().getName().toLowerCase())) {
                        sb.append(this.e.get(next));
                        sb.append(";");
                        break;
                    }
                }
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.d.put(strC, string);
    }

    public final void c() {
        new Thread(new b()).start();
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        X509TrustManager x509TrustManager = this.a;
        if (x509TrustManager != null) {
            x509TrustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public synchronized void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        try {
            try {
                X509TrustManager x509TrustManager = this.a;
                if (x509TrustManager != null) {
                    x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                    if (!e(x509CertificateArr)) {
                        throw new CertificateException("checkServerTrusted Proxy Certificate");
                    }
                    this.i.submit(new a(x509CertificateArr));
                }
            } finally {
            }
        } catch (CertificateException e) {
            Log.d("CustomTrustManager", "checkServerTrusted error-1: " + e.getMessage());
            throw e;
        } catch (Throwable th) {
            Log.d("CustomTrustManager", "checkServerTrusted error-2: " + th.getMessage());
            throw new CertificateException(th);
        }
    }

    public final boolean d(X509Certificate[] x509CertificateArr, List<String> list) {
        boolean z;
        X509Certificate[] x509CertificateArrA = x13.a(list, this.c);
        if (x509CertificateArrA == null) {
            return false;
        }
        try {
            z = false;
            for (X509Certificate x509Certificate : x509CertificateArr) {
                String lowerCase = x509Certificate.getIssuerDN().getName().toLowerCase();
                int length = x509CertificateArrA.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (lowerCase.equals(x509CertificateArrA[i].getSubjectDN().getName().toLowerCase())) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (z) {
                    break;
                }
            }
        } catch (Throwable th) {
            Log.w("CustomTrustManager", "isAllSysCerts failed : " + th.getMessage());
        }
        return z;
    }

    public final boolean e(X509Certificate[] x509CertificateArr) {
        if (this.g.get()) {
            return !h(x509CertificateArr);
        }
        if (f(x509CertificateArr)) {
            return true;
        }
        if (!g(x509CertificateArr)) {
            return false;
        }
        i(x509CertificateArr);
        return true;
    }

    public final boolean f(X509Certificate[] x509CertificateArr) {
        String[] strArrSplit;
        String strC = x13.c(x509CertificateArr[0]);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(strC)) {
            String str = this.d.containsKey(strC) ? this.d.get(strC) : null;
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split(";")) != null) {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2) && !arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
            }
        }
        return d(x509CertificateArr, arrayList);
    }

    public final boolean g(X509Certificate[] x509CertificateArr) {
        j();
        return !h(x509CertificateArr);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        X509TrustManager x509TrustManager = this.a;
        return x509TrustManager != null ? x509TrustManager.getAcceptedIssuers() : new X509Certificate[0];
    }

    public final boolean h(X509Certificate[] x509CertificateArr) {
        try {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                String lowerCase = x509Certificate.getIssuerDN().getName().toLowerCase();
                Iterator<X509Certificate> it = this.f.iterator();
                while (it.hasNext()) {
                    if (lowerCase.equals(it.next().getSubjectDN().getName().toLowerCase())) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Log.w("CustomTrustManager", "isUserCerts failed : " + th.getMessage());
        }
        return false;
    }

    public final void i(X509Certificate[] x509CertificateArr) {
        String strC = x13.c(x509CertificateArr[0]);
        if (!TextUtils.isEmpty(strC) && this.g.get() && this.d.containsKey(strC)) {
            this.d.remove(strC);
        }
    }

    public final void j() {
        if (this.g.get()) {
            return;
        }
        synchronized (this.h) {
            if (!this.g.get()) {
                try {
                    this.h.wait();
                } catch (InterruptedException e) {
                    Log.w("CustomTrustManager", "waitUntileLocalCertsLoaded failed : " + e.getMessage());
                }
            }
        }
    }
}
