package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes8.dex */
public class oi6 {
    public static final String c = "oi6";
    public static final Integer d = 3;
    public OkHttpClient a;
    public HashMap<String, Call> b;

    public class a implements odd<Float> {
        public final /* synthetic */ oj6 a;
        public final /* synthetic */ String b;

        public a(oj6 oj6Var, String str) {
            this.a = oj6Var;
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Float> addVar) throws Exception {
            Response responseExecute;
            ResponseBody responseBodyBody;
            InputStream inputStreamByteStream;
            String strC = this.a.c();
            FileOutputStream fileOutputStream = null;
            try {
                File file = new File(this.a.b());
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.a.a());
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                Call callNewCall = oi6.this.a.newCall(new Request.Builder().url(strC).build());
                oi6.this.b.put(this.b, callNewCall);
                responseExecute = callNewCall.execute();
                try {
                    responseBodyBody = responseExecute.body();
                    try {
                        long contentLength = responseBodyBody.getContentLength();
                        byte[] bArr = new byte[2048];
                        inputStreamByteStream = responseBodyBody.byteStream();
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                            long j = 0;
                            while (true) {
                                try {
                                    int i = inputStreamByteStream.read(bArr);
                                    if (i == -1) {
                                        fileOutputStream2.flush();
                                        oi6.this.b.remove(this.b);
                                        addVar.onComplete();
                                        oi6.this.h(fileOutputStream2);
                                        oi6.this.h(inputStreamByteStream);
                                        oi6.this.h(responseBodyBody);
                                        oi6.this.h(responseExecute);
                                        return;
                                    }
                                    fileOutputStream2.write(bArr, 0, i);
                                    j += i;
                                    addVar.onNext(Float.valueOf((j * 100.0f) / contentLength));
                                } catch (Throwable th) {
                                    th = th;
                                    fileOutputStream = fileOutputStream2;
                                    oi6.this.h(fileOutputStream);
                                    oi6.this.h(inputStreamByteStream);
                                    oi6.this.h(responseBodyBody);
                                    oi6.this.h(responseExecute);
                                    throw th;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamByteStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    responseBodyBody = null;
                    inputStreamByteStream = responseBodyBody;
                    oi6.this.h(fileOutputStream);
                    oi6.this.h(inputStreamByteStream);
                    oi6.this.h(responseBodyBody);
                    oi6.this.h(responseExecute);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                responseExecute = null;
                responseBodyBody = null;
            }
        }
    }

    public class b implements odd<Float> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Float> addVar) throws Exception {
            addVar.onError(new Throwable("retry fail"));
        }
    }

    public static class c {
        public static oi6 a = new oi6();
    }

    public static /* synthetic */ Integer c(Throwable th, Integer num) {
        return num;
    }

    public static oi6 j() {
        return c.a;
    }

    public final void h(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public ocd<Float> i(final String str, String str2, String str3) {
        return ocd.d0(new oj6(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.gi6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.k(str, (oj6) obj);
            }
        }).u0(new g98() { // from class: com.oplus.aiunit.vision.ji6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.m((ocd) obj);
            }
        });
    }

    public final /* synthetic */ udd k(String str, oj6 oj6Var) throws Throwable {
        return ocd.q(new a(oj6Var, str));
    }

    public final /* synthetic */ udd l(Integer num) throws Throwable {
        f2b.c(c, "retry =" + num);
        return num == d ? ocd.q(new b()) : ocd.N0(3L, TimeUnit.SECONDS);
    }

    public final /* synthetic */ udd m(ocd ocdVar) throws Throwable {
        return ocdVar.e1(ocd.q0(1, d.intValue()), new mk1() { // from class: com.oplus.aiunit.vision.li6
            @Override // com.oplus.aiunit.vision.mk1
            public final Object apply(Object obj, Object obj2) {
                return oi6.c((Throwable) obj, (Integer) obj2);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.mi6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.l((Integer) obj);
            }
        });
    }

    public oi6() {
        this.b = new HashMap<>();
        this.a = new OkHttpClient();
    }
}
