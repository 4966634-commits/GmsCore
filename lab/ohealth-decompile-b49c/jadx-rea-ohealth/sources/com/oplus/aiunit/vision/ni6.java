package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class ni6 {
    public static final Integer c = 3;
    public final OkHttpClient a;
    public final HashMap<String, Call> b;

    public class a implements odd<Float> {
        public final /* synthetic */ mj6 a;
        public final /* synthetic */ String b;

        public a(mj6 mj6Var, String str) {
            this.a = mj6Var;
            this.b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:52:0x013d  */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
        /* JADX WARN: Type inference failed for: r7v4 */
        /* JADX WARN: Type inference failed for: r7v8, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
        @Override // com.oplus.aiunit.vision.odd
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(add<Float> addVar) throws Exception {
            Response responseExecute;
            InputStream inputStreamByteStream;
            Response response;
            ?? fileOutputStream;
            Object obj;
            String strC = this.a.c();
            InputStream inputStream = null;
            try {
                File file = new File(this.a.b());
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, this.a.a());
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                Call callNewCall = ni6.this.a.newCall(new Request.Builder().url(strC).addHeader("Connection", "close").build());
                ni6.this.b.put(this.b, callNewCall);
                responseExecute = callNewCall.execute();
                try {
                    long contentLength = responseExecute.body().getContentLength();
                    byte[] bArr = new byte[2048];
                    inputStreamByteStream = responseExecute.body().byteStream();
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        long j = 0;
                        while (true) {
                            try {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += i;
                                float f = (j * 100.0f) / contentLength;
                                if (addVar.isDisposed()) {
                                    break;
                                } else {
                                    addVar.onNext(Float.valueOf(f));
                                }
                            } catch (Exception e) {
                                response = responseExecute;
                                e = e;
                                obj = fileOutputStream;
                                inputStream = inputStreamByteStream;
                                fileOutputStream = obj;
                                try {
                                    hnp.g("DownLoadUtils", "download exception " + e);
                                    if (!addVar.isDisposed()) {
                                        addVar.onError(e);
                                    }
                                    ni6.this.e(fileOutputStream);
                                    ni6.this.e(inputStream);
                                    ni6.this.e(response);
                                    if (response != null) {
                                        ni6.this.e(response.body());
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    inputStreamByteStream = inputStream;
                                    responseExecute = response;
                                    inputStream = fileOutputStream;
                                    ni6.this.e(inputStream);
                                    ni6.this.e(inputStreamByteStream);
                                    ni6.this.e(responseExecute);
                                    if (responseExecute != null) {
                                        ni6.this.e(responseExecute.body());
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = fileOutputStream;
                                ni6.this.e(inputStream);
                                ni6.this.e(inputStreamByteStream);
                                ni6.this.e(responseExecute);
                                if (responseExecute != null) {
                                }
                                throw th;
                            }
                        }
                        fileOutputStream.flush();
                        ni6.this.b.remove(this.b);
                        if (!addVar.isDisposed()) {
                            addVar.onComplete();
                        }
                        ni6.this.e(fileOutputStream);
                        ni6.this.e(inputStreamByteStream);
                        ni6.this.e(responseExecute);
                        ni6.this.e(responseExecute.body());
                    } catch (Exception e2) {
                        response = responseExecute;
                        e = e2;
                        obj = null;
                    } catch (Throwable th3) {
                        th = th3;
                        ni6.this.e(inputStream);
                        ni6.this.e(inputStreamByteStream);
                        ni6.this.e(responseExecute);
                        if (responseExecute != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    response = responseExecute;
                    e = e3;
                    fileOutputStream = 0;
                } catch (Throwable th4) {
                    th = th4;
                    inputStreamByteStream = null;
                }
            } catch (Exception e4) {
                e = e4;
                response = null;
                fileOutputStream = 0;
            } catch (Throwable th5) {
                th = th5;
                responseExecute = null;
                inputStreamByteStream = null;
            }
        }
    }

    public static class b {
        public static ni6 a = new ni6();
    }

    public static ni6 g() {
        return b.a;
    }

    public final void e(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public ocd<Float> f(final String str, String str2, String str3) {
        return ocd.d0(new mj6(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.fi6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.h(str, (mj6) obj);
            }
        });
    }

    public final /* synthetic */ udd h(String str, mj6 mj6Var) throws Throwable {
        return ocd.q(new a(mj6Var, str));
    }

    public ni6() {
        this.b = new HashMap<>();
        this.a = new OkHttpClient();
    }
}
