package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes8.dex */
public class ti6 {
    public final OkHttpClient a;
    public final Map<String, Call> b;

    public static class a {
        public static ti6 a = new ti6();
    }

    public static ti6 d() {
        return a.a;
    }

    public ocd<Float> c(final String str, String str2, String str3, final boolean z) {
        return ocd.d0(new kj6(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.di6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.f(str, z, (kj6) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[Catch: all -> 0x00f0, SYNTHETIC, TRY_LEAVE, TryCatch #9 {all -> 0x00f0, blocks: (B:36:0x00e0, B:62:0x0113, B:61:0x0110, B:58:0x010b), top: B:96:0x005c, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[Catch: all -> 0x00ed, SYNTHETIC, TRY_LEAVE, TryCatch #6 {all -> 0x00ed, blocks: (B:37:0x00e3, B:70:0x0124, B:69:0x0121, B:66:0x011c), top: B:87:0x0058, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[Catch: Exception -> 0x00eb, SYNTHETIC, TRY_LEAVE, TryCatch #4 {Exception -> 0x00eb, blocks: (B:10:0x0054, B:38:0x00e6, B:78:0x0133, B:77:0x0130, B:74:0x012b), top: B:89:0x0054, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.oplus.aiunit.vision.kj6] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v2, types: [okhttp3.ResponseBody] */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9, types: [okhttp3.ResponseBody] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void e(kj6 kj6Var, String str, boolean z, add addVar) throws Throwable {
        Response response;
        Throwable th;
        long contentLength;
        byte[] bArr;
        long j;
        int i;
        String strC = kj6Var.c();
        File file = new File(kj6Var.b());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, kj6Var.a());
        if (file2.exists()) {
            file2.delete();
        } else {
            file2.createNewFile();
        }
        Call callNewCall = this.a.newCall(new Request.Builder().url(strC).addHeader("Connection", "close").build());
        this.b.put(str, callNewCall);
        try {
            Response responseExecute = callNewCall.execute();
            try {
                try {
                    ResponseBody responseBodyBody = responseExecute.body();
                    try {
                        try {
                            InputStream inputStreamByteStream = responseBodyBody.byteStream();
                            try {
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        contentLength = responseBodyBody.getContentLength();
                                        bArr = new byte[4096];
                                        j = 0;
                                        i = 0;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        response = responseExecute;
                                    }
                                    while (true) {
                                        int i2 = inputStreamByteStream.read(bArr);
                                        response = responseExecute;
                                        if (i2 == -1) {
                                            break;
                                        }
                                        try {
                                            fileOutputStream.write(bArr, 0, i2);
                                            kj6Var = responseBodyBody;
                                            j += i2;
                                            float f = (j * 99.0f) / contentLength;
                                            int i3 = (int) f;
                                            if (i != i3) {
                                                try {
                                                    addVar.onNext(Float.valueOf(f));
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                }
                                            }
                                            i = i3;
                                            responseExecute = response;
                                            responseBodyBody = kj6Var;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            kj6Var = responseBodyBody;
                                            th = th;
                                            fileOutputStream.close();
                                            throw th;
                                        }
                                        th = th3;
                                        th = th;
                                        try {
                                            fileOutputStream.close();
                                            throw th;
                                        } catch (Throwable th5) {
                                            th.addSuppressed(th5);
                                            throw th;
                                        }
                                    }
                                    kj6Var = responseBodyBody;
                                    fileOutputStream.flush();
                                    if (z) {
                                        try {
                                            u1q.h(file2, file);
                                            hp7.h(file2.getPath());
                                        } catch (Exception e) {
                                            f2b.g("DownLoadUtils", "download zip error " + e.getMessage());
                                        }
                                    }
                                    addVar.onNext(Float.valueOf(100.0f));
                                    this.b.remove(str);
                                    fileOutputStream.close();
                                    inputStreamByteStream.close();
                                    kj6Var.close();
                                    response.close();
                                } catch (Throwable th6) {
                                    th = th6;
                                    response = responseExecute;
                                    kj6Var = responseBodyBody;
                                    Throwable th7 = th;
                                    if (inputStreamByteStream != null) {
                                        throw th7;
                                    }
                                    try {
                                        inputStreamByteStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                Throwable th72 = th;
                                if (inputStreamByteStream != null) {
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            Throwable th11 = th;
                            if (kj6Var != 0) {
                                throw th11;
                            }
                            try {
                                kj6Var.close();
                                throw th11;
                            } catch (Throwable th12) {
                                th11.addSuppressed(th12);
                                throw th11;
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        response = responseExecute;
                        kj6Var = responseBodyBody;
                        Throwable th112 = th;
                        if (kj6Var != 0) {
                        }
                    }
                } catch (Throwable th14) {
                    th = th14;
                    response = responseExecute;
                    Throwable th15 = th;
                    if (response != null) {
                        throw th15;
                    }
                    try {
                        response.close();
                        throw th15;
                    } catch (Throwable th16) {
                        th15.addSuppressed(th16);
                        throw th15;
                    }
                }
            } catch (Throwable th17) {
                th = th17;
                Throwable th152 = th;
                if (response != null) {
                }
            }
        } catch (Exception e2) {
            f2b.g("DownLoadUtils", "download error " + e2.getMessage());
            addVar.onError(e2);
        }
    }

    public final /* synthetic */ udd f(final String str, final boolean z, final kj6 kj6Var) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hi6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.e(kj6Var, str, z, addVar);
            }
        });
    }

    public ti6() {
        this.b = new HashMap();
        this.a = new OkHttpClient();
    }
}
