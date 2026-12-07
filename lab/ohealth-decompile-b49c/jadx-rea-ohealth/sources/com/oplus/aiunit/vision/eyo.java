package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g3h;
import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;

/* loaded from: classes2.dex */
public class eyo {
    public g3h a;

    public static class a {
        public static final eyo a = new eyo();
    }

    public interface b {
        void onResult(boolean z);
    }

    public static /* synthetic */ void c(String str, vfl vflVar, boolean z) {
        if (z) {
            dnh.j(jf8.a(), str, vflVar.t());
        }
    }

    public static eyo e() {
        return a.a;
    }

    public ocd<ResponseBody> d(String str, final String str2, final String str3, final String str4, final vfl vflVar) {
        final long jH = h(str2, str3, str4, vflVar);
        hnp.a("WatchFaceResDownloader", "[downloadResources] --> start url=" + str + " range " + jH);
        return ((sh3) this.a.c(sh3.class)).a(String.format("bytes=%s-", Long.toString(jH)), str).N(new g98() { // from class: com.oplus.aiunit.vision.cyo
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.g(jH, str2, vflVar, str3, str4, (ResponseBody) obj);
            }
        });
    }

    public final void f() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().retryOnConnectionFailure(true).addInterceptor(new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: com.oplus.aiunit.vision.byo
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str) {
                hnp.d("WatchFaceResDownloader", str);
            }
        }));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = new g3h.b().g(builderAddInterceptor.connectTimeout(20L, timeUnit).writeTimeout(20L, timeUnit).readTimeout(20L, timeUnit).build()).c(oi.b.b()).a(ueh.d()).e();
    }

    public final /* synthetic */ udd g(long j, final String str, final vfl vflVar, String str2, String str3, ResponseBody responseBody) throws Throwable {
        long contentLength = responseBody.getContentLength();
        if (j == 0) {
            dnh.m(jf8.a(), str, contentLength, vflVar.t());
        }
        i(responseBody.byteStream(), j, responseBody.getContentLength(), str2, str3, new b() { // from class: com.oplus.aiunit.vision.dyo
            @Override // com.oplus.aiunit.vision.eyo.b
            public final void onResult(boolean z) {
                eyo.c(str, vflVar, z);
            }
        });
        return ocd.d0(responseBody);
    }

    public final long h(String str, String str2, String str3, vfl vflVar) {
        File file = new File(str2, str3);
        if (!file.exists()) {
            return 0L;
        }
        long jC = dnh.c(jf8.a(), str, vflVar);
        long length = file.length();
        if (length < jC) {
            return length;
        }
        hnp.a("WatchFaceResDownloader", file.getAbsolutePath() + " delete result = " + file.delete());
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(InputStream inputStream, long j, long j2, String str, String str2, b bVar) throws Throwable {
        long j3;
        long j4;
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        try {
            try {
                bArr = new byte[2048];
                File file = new File(str, str2);
                File file2 = new File(str);
                if (!file2.exists()) {
                    try {
                        hnp.a("WatchFaceResDownloader", file2.getAbsolutePath() + " mkdirs result = " + file2.mkdirs());
                    } catch (Exception e) {
                        e = e;
                        j4 = j;
                        randomAccessFile = null;
                        hnp.b("WatchFaceResDownloader", "[writeToFile] --> Exception " + e.getMessage());
                        hnp.a("WatchFaceResDownloader", "[writeToFile] --> length=" + j2 + " total " + j4);
                        if (bVar != null) {
                        }
                        pt9.a(randomAccessFile, "WatchFaceResDownloader");
                        pt9.a(inputStream, "WatchFaceResDownloader");
                        return;
                    } catch (Throwable th) {
                        th = th;
                        j3 = j;
                        randomAccessFile = null;
                        hnp.a("WatchFaceResDownloader", "[writeToFile] --> length=" + j2 + " total " + j3);
                        if (bVar != null) {
                        }
                        pt9.a(randomAccessFile, "WatchFaceResDownloader");
                        pt9.a(inputStream, "WatchFaceResDownloader");
                        throw th;
                    }
                }
                randomAccessFile = new RandomAccessFile(file, "rw");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            j4 = j;
        } catch (Throwable th3) {
            th = th3;
            j3 = j;
        }
        try {
            randomAccessFile.seek(j);
            j4 = j;
            int i = 0;
            while (true) {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    randomAccessFile.write(bArr, 0, i2);
                    j4 += i2;
                    int i3 = (int) ((100 * j4) / (j2 + j));
                    if (i3 > 0 && i3 != i) {
                        hnp.a("WatchFaceResDownloader", "[writeToFile] --> download filePath = " + str + " progress = " + i3);
                    }
                    i = i3;
                } catch (Exception e3) {
                    e = e3;
                    hnp.b("WatchFaceResDownloader", "[writeToFile] --> Exception " + e.getMessage());
                    hnp.a("WatchFaceResDownloader", "[writeToFile] --> length=" + j2 + " total " + j4);
                    if (bVar != null) {
                        bVar.onResult(j4 == j2 + j);
                    }
                    pt9.a(randomAccessFile, "WatchFaceResDownloader");
                    pt9.a(inputStream, "WatchFaceResDownloader");
                    return;
                }
            }
            hnp.a("WatchFaceResDownloader", "[writeToFile] --> length=" + j2 + " total " + j4);
            if (bVar != null) {
                bVar.onResult(j4 == j2 + j);
            }
            pt9.a(randomAccessFile, "WatchFaceResDownloader");
            pt9.a(inputStream, "WatchFaceResDownloader");
        } catch (Exception e4) {
            e = e4;
            j4 = j;
        } catch (Throwable th4) {
            th = th4;
            j3 = j;
            hnp.a("WatchFaceResDownloader", "[writeToFile] --> length=" + j2 + " total " + j3);
            if (bVar != null) {
                bVar.onResult(j3 == j2 + j);
            }
            pt9.a(randomAccessFile, "WatchFaceResDownloader");
            pt9.a(inputStream, "WatchFaceResDownloader");
            throw th;
        }
    }

    public eyo() {
        f();
    }
}
