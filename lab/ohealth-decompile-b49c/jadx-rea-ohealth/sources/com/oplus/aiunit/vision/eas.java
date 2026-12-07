package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

@WorkerThread
/* loaded from: classes3.dex */
public final class eas implements Runnable {
    public final URL i;
    public final r9s j;
    public final String k;
    public final Map<String, String> l;
    public final /* synthetic */ v9s m;

    public eas(v9s v9sVar, String str, URL url, byte[] bArr, Map<String, String> map, r9s r9sVar) {
        this.m = v9sVar;
        ise.f(str);
        ise.l(url);
        ise.l(r9sVar);
        this.i = url;
        this.j = r9sVar;
        this.k = str;
        this.l = null;
    }

    public final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        this.j.a(this.k, i, exc, bArr, map);
    }

    public final void b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) throws IllegalStateException {
        this.m.zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.aas
            @Override // java.lang.Runnable
            public final void run() {
                this.i.a(i, exc, bArr, map);
            }
        });
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields;
        this.m.g();
        int responseCode = 0;
        try {
            URLConnection uRLConnectionB = r1r.a().b(this.i, "client-measurement");
            if (!(uRLConnectionB instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionB;
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                responseCode = httpURLConnection.getResponseCode();
                headerFields = httpURLConnection.getHeaderFields();
                try {
                    v9s v9sVar = this.m;
                    byte[] bArrQ = v9s.q(httpURLConnection);
                    httpURLConnection.disconnect();
                    b(responseCode, null, bArrQ, headerFields);
                } catch (IOException e) {
                    e = e;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, e, null, headerFields);
                } catch (Throwable th) {
                    th = th;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    b(responseCode, null, null, headerFields);
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                headerFields = null;
            } catch (Throwable th2) {
                th = th2;
                headerFields = null;
            }
        } catch (IOException e3) {
            e = e3;
            httpURLConnection = null;
            headerFields = null;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
            headerFields = null;
        }
    }
}
