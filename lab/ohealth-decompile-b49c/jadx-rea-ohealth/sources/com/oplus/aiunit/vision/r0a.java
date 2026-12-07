package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* loaded from: classes4.dex */
public class r0a implements Closeable, AutoCloseable {
    public final URL i;

    @Nullable
    public volatile Future<?> j;

    @Nullable
    public nkm<Bitmap> k;

    public r0a(URL url) {
        this.i = url;
    }

    @Nullable
    public static r0a C(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new r0a(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    public static /* synthetic */ void h(r0a r0aVar, nlm nlmVar) {
        r0aVar.getClass();
        try {
            nlmVar.c(r0aVar.v());
        } catch (Exception e) {
            nlmVar.b(e);
        }
    }

    public final byte[] B() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.i.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = p52.d(p52.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.i);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public nkm<Bitmap> S() {
        return (nkm) ise.l(this.k);
    }

    public void T(ExecutorService executorService) {
        final nlm nlmVar = new nlm();
        this.j = executorService.submit(new Runnable() { // from class: com.oplus.aiunit.vision.q0a
            @Override // java.lang.Runnable
            public final void run() {
                r0a.h(this.i, nlmVar);
            }
        });
        this.k = nlmVar.a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.j.cancel(true);
    }

    public Bitmap v() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.i);
        }
        byte[] bArrB = B();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrB, 0, bArrB.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.i);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.i);
        }
        return bitmapDecodeByteArray;
    }
}
