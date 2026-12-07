package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.oplus.aiunit.vision.fy4;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes9.dex */
public class wn9 implements fy4<InputStream> {

    @VisibleForTesting
    public static final b o = new a();
    public final gf8 i;
    public final int j;
    public final b k;
    public HttpURLConnection l;
    public InputStream m;
    public volatile boolean n;

    public static class a implements b {
        @Override // com.oplus.aiunit.vision.wn9.b
        public HttpURLConnection a(URL url) throws IOException {
            return (HttpURLConnection) url.openConnection();
        }
    }

    public interface b {
        HttpURLConnection a(URL url) throws IOException;
    }

    public wn9(gf8 gf8Var, int i) {
        this(gf8Var, i, o);
    }

    public static int d(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    public static boolean g(int i) {
        return i / 100 == 2;
    }

    public static boolean h(int i) {
        return i / 100 == 3;
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.oplus.aiunit.vision.fy4
    @NonNull
    public DataSource b() {
        return DataSource.REMOTE;
    }

    public final HttpURLConnection c(URL url, Map<String, String> map) throws HttpException {
        try {
            HttpURLConnection httpURLConnectionA = this.k.a(url);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnectionA.addRequestProperty(entry.getKey(), entry.getValue());
            }
            httpURLConnectionA.setConnectTimeout(this.j);
            httpURLConnectionA.setReadTimeout(this.j);
            httpURLConnectionA.setUseCaches(false);
            httpURLConnectionA.setDoInput(true);
            httpURLConnectionA.setInstanceFollowRedirects(false);
            return httpURLConnectionA;
        } catch (IOException e) {
            throw new HttpException("URL.openConnection threw", 0, e);
        }
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void cancel() {
        this.n = true;
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void cleanup() throws IOException {
        InputStream inputStream = this.m;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.l = null;
    }

    @Override // com.oplus.aiunit.vision.fy4
    public void e(@NonNull Priority priority, @NonNull fy4.a<? super InputStream> aVar) {
        long jB = q1b.b();
        try {
            try {
                aVar.c(i(this.i.h(), 0, null, this.i.e()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + q1b.a(jB));
                }
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                aVar.d(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + q1b.a(jB));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + q1b.a(jB));
            }
            throw th;
        }
    }

    public final InputStream f(HttpURLConnection httpURLConnection) throws HttpException {
        try {
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.m = l64.v(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
                }
                this.m = httpURLConnection.getInputStream();
            }
            return this.m;
        } catch (IOException e) {
            throw new HttpException("Failed to obtain InputStream", d(httpURLConnection), e);
        }
    }

    public final InputStream i(URL url, int i, URL url2, Map<String, String> map) throws IOException {
        if (i >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        HttpURLConnection httpURLConnectionC = c(url, map);
        this.l = httpURLConnectionC;
        try {
            httpURLConnectionC.connect();
            this.m = this.l.getInputStream();
            if (this.n) {
                return null;
            }
            int iD = d(this.l);
            if (g(iD)) {
                return f(this.l);
            }
            if (!h(iD)) {
                if (iD == -1) {
                    throw new HttpException(iD);
                }
                try {
                    throw new HttpException(this.l.getResponseMessage(), iD);
                } catch (IOException e) {
                    throw new HttpException("Failed to get a response message", iD, e);
                }
            }
            String headerField = this.l.getHeaderField("Location");
            if (TextUtils.isEmpty(headerField)) {
                throw new HttpException("Received empty or null redirect url", iD);
            }
            try {
                URL url3 = new URL(url, headerField);
                cleanup();
                return i(url3, i + 1, url, map);
            } catch (MalformedURLException e2) {
                throw new HttpException("Bad redirect url: " + headerField, iD, e2);
            }
        } catch (IOException e3) {
            throw new HttpException("Failed to connect or obtain data", d(this.l), e3);
        }
    }

    @VisibleForTesting
    public wn9(gf8 gf8Var, int i, b bVar) {
        this.i = gf8Var;
        this.j = i;
        this.k = bVar;
    }
}
