package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pm7;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes8.dex */
public class pm7 {
    public static final Integer c = 3;
    public final OkHttpClient a;
    public final HashMap<String, Call> b;

    public static class a {
        public final String a;
        public final String b;
        public final String c;

        public a(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }
    }

    public static class b {
        public static pm7 a = new pm7();
    }

    public static /* synthetic */ udd b(Integer num) {
        f2b.c("FileDownLoader", "retry =" + num);
        return num.intValue() == c.intValue() ? ocd.q(new odd() { // from class: com.oplus.aiunit.vision.om7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                addVar.onError(new Throwable("retry fail"));
            }
        }) : ocd.N0(3L, TimeUnit.SECONDS);
    }

    public static /* synthetic */ Integer d(Throwable th, Integer num) {
        f2b.g("FileDownLoader", "Downlaod agps error=" + th);
        th.getClass();
        return num;
    }

    public static pm7 k() {
        return b.a;
    }

    public void g(String str) {
        Call callRemove = this.b.remove(str);
        if (callRemove != null) {
            callRemove.cancel();
        }
    }

    public final void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public ocd<Float> i(String str, String str2, String str3) {
        return j(str, str2, str3, null);
    }

    public ocd<Float> j(final String str, String str2, String str3, final String str4) {
        return ocd.d0(new a(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.jm7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m(str, str4, (pm7.a) obj);
            }
        }).u0(new g98() { // from class: com.oplus.aiunit.vision.km7
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ((ocd) obj).e1(ocd.q0(1, pm7.c.intValue()), new mk1() { // from class: com.oplus.aiunit.vision.mm7
                    @Override // com.oplus.aiunit.vision.mk1
                    public final Object apply(Object obj2, Object obj3) {
                        return pm7.d((Throwable) obj2, (Integer) obj3);
                    }
                }).N(new g98() { // from class: com.oplus.aiunit.vision.nm7
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj2) {
                        return pm7.b((Integer) obj2);
                    }
                });
            }
        });
    }

    public final /* synthetic */ void l(a aVar, String str, String str2, add addVar) throws Throwable {
        Response responseExecute;
        File file;
        InputStream inputStreamByteStream;
        String str3 = aVar.a;
        Closeable closeable = null;
        try {
            File file2 = new File(aVar.b);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            file = new File(file2, aVar.c);
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
                Call callNewCall = this.a.newCall(new Request.Builder().url(str3).build());
                this.b.put(str, callNewCall);
                responseExecute = callNewCall.execute();
                try {
                    long contentLength = responseExecute.body().getContentLength();
                    byte[] bArr = new byte[4096];
                    inputStreamByteStream = responseExecute.body().byteStream();
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        long j = 0;
                        while (true) {
                            try {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += i;
                                addVar.onNext(Float.valueOf((j * 100.0f) / contentLength));
                            } catch (Throwable th) {
                                th = th;
                                closeable = fileOutputStream;
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    this.b.remove(str);
                                    h(closeable);
                                    h(inputStreamByteStream);
                                    h(responseExecute);
                                    if (file != null) {
                                        file.delete();
                                    }
                                    throw th2;
                                }
                            }
                        }
                        fileOutputStream.flush();
                        this.b.remove(str);
                        h(fileOutputStream);
                        h(inputStreamByteStream);
                        h(responseExecute);
                        if (str2 == null || str2.equals(o6b.c(file))) {
                            f2b.g("download", "check md5 success, required md5=" + str2);
                            addVar.onComplete();
                            return;
                        }
                        f2b.g("download", "check md5 fail, required md5=" + str2 + ", fileMd5=" + o6b.c(file));
                        file.delete();
                        addVar.onError(new Throwable("check md5 fail"));
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamByteStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                responseExecute = null;
                inputStreamByteStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            responseExecute = null;
            file = null;
            inputStreamByteStream = null;
        }
    }

    public final /* synthetic */ udd m(final String str, final String str2, final a aVar) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.lm7
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.l(aVar, str, str2, addVar);
            }
        });
    }

    public pm7() {
        this.b = new HashMap<>();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = builder.connectTimeout(15L, timeUnit).readTimeout(15L, timeUnit).build();
    }
}
