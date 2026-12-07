package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes8.dex */
public class ui6 {
    public final OkHttpClient a;
    public final Map<String, Call> b;

    public static class a {
        public static ui6 a = new ui6();
    }

    public static ui6 g() {
        return a.a;
    }

    public void d(String str) {
        Call callRemove = this.b.remove(str);
        if (callRemove != null) {
            callRemove.cancel();
        }
    }

    public ocd<Float> e(String str, String str2, String str3, boolean z) {
        return f(str, str2, str3, z, true);
    }

    public ocd<Float> f(final String str, String str2, String str3, final boolean z, final boolean z2) {
        return ocd.d0(new lj6(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.ei6
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.j(str, z, z2, (lj6) obj);
            }
        });
    }

    public final /* synthetic */ void h(Call call, String str) throws Throwable {
        call.cancel();
        this.b.remove(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[Catch: all -> 0x0128, SYNTHETIC, TRY_LEAVE, TryCatch #5 {all -> 0x0128, blocks: (B:58:0x0124, B:95:0x018e, B:94:0x018b, B:75:0x014b, B:91:0x0186), top: B:134:0x0064, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[Catch: all -> 0x013f, SYNTHETIC, TRY_LEAVE, TryCatch #16 {all -> 0x013f, blocks: (B:62:0x012c, B:103:0x019f, B:102:0x019c, B:76:0x014e, B:99:0x0197), top: B:127:0x0060, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[Catch: all -> 0x0139, Exception -> 0x013c, SYNTHETIC, TRY_LEAVE, TryCatch #10 {Exception -> 0x013c, blocks: (B:63:0x012f, B:111:0x01b0, B:110:0x01ad, B:77:0x0151), top: B:140:0x005c }] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.oplus.aiunit.vision.lj6] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v14, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r21v2, types: [okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void i(lj6 lj6Var, final String str, boolean z, boolean z2, add addVar) throws Throwable {
        Response responseExecute;
        Throwable th;
        int iCode;
        Call call;
        String strC = lj6Var.c();
        File file = new File(lj6Var.b());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, lj6Var.a());
        if (file2.exists()) {
            file2.delete();
        } else {
            file2.createNewFile();
        }
        final Call callNewCall = this.a.newCall(new Request.Builder().url(strC).addHeader("Connection", "close").build());
        this.b.put(str, callNewCall);
        addVar.setCancellable(new it2() { // from class: com.oplus.aiunit.vision.ki6
            @Override // com.oplus.aiunit.vision.it2
            public final void cancel() throws Throwable {
                this.a.h(callNewCall, str);
            }
        });
        try {
            try {
                try {
                    responseExecute = callNewCall.execute();
                } catch (Exception e) {
                    e = e;
                    if (!callNewCall.getCanceled() && !addVar.isDisposed()) {
                        f2b.g("DownLoadUtils", "download error " + e.getMessage());
                        addVar.tryOnError(e);
                        return;
                    }
                    f2b.c("DownLoadUtils", "download canceled " + strC);
                }
            } catch (Exception e2) {
                e = e2;
                if (!callNewCall.getCanceled()) {
                    f2b.g("DownLoadUtils", "download error " + e.getMessage());
                    addVar.tryOnError(e);
                    return;
                }
                f2b.c("DownLoadUtils", "download canceled " + strC);
            }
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
                                        iCode = responseExecute.code();
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        if (iCode != 200) {
                                            throw new IllegalStateException("erroe code " + iCode);
                                        }
                                        long contentLength = responseBodyBody.getContentLength();
                                        byte[] bArr = new byte[4096];
                                        long j = 0;
                                        int i = 0;
                                        while (true) {
                                            if (!addVar.isDisposed()) {
                                                int i2 = inputStreamByteStream.read(bArr);
                                                call = callNewCall;
                                                if (i2 == -1) {
                                                    break;
                                                }
                                                try {
                                                    fileOutputStream.write(bArr, 0, i2);
                                                    Response response = responseExecute;
                                                    long j2 = j + i2;
                                                    j = j2;
                                                    float f = (j2 * 99.0f) / contentLength;
                                                    int i3 = (int) f;
                                                    if (i != i3 && !addVar.isDisposed()) {
                                                        addVar.onNext(Float.valueOf(f));
                                                    }
                                                    responseExecute = response;
                                                    i = i3;
                                                    callNewCall = call;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    lj6Var = responseExecute;
                                                    th = th;
                                                    try {
                                                        fileOutputStream.close();
                                                        throw th;
                                                    } catch (Throwable th4) {
                                                        th.addSuppressed(th4);
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                call = callNewCall;
                                                break;
                                            }
                                        }
                                        lj6Var = responseExecute;
                                        if (!addVar.isDisposed() && !call.getCanceled()) {
                                            fileOutputStream.flush();
                                            if (z) {
                                                try {
                                                    u1q.h(file2, file);
                                                    if (z2) {
                                                        hp7.h(file2.getPath());
                                                    }
                                                } catch (Exception e3) {
                                                    f2b.g("DownLoadUtils", "download zip error " + e3.getMessage());
                                                }
                                            }
                                            if (!addVar.isDisposed() && !call.getCanceled()) {
                                                addVar.onNext(Float.valueOf(100.0f));
                                                addVar.onComplete();
                                            }
                                            fileOutputStream.close();
                                            if (inputStreamByteStream != null) {
                                                inputStreamByteStream.close();
                                            }
                                            responseBodyBody.close();
                                            lj6Var.close();
                                            return;
                                        }
                                        fileOutputStream.close();
                                        if (inputStreamByteStream != null) {
                                            inputStreamByteStream.close();
                                        }
                                        responseBodyBody.close();
                                        lj6Var.close();
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th = th;
                                        fileOutputStream.close();
                                        throw th;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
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
                                lj6Var = responseExecute;
                                Throwable th72 = th;
                                if (inputStreamByteStream != null) {
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            Throwable th11 = th;
                            if (responseBodyBody != null) {
                                throw th11;
                            }
                            try {
                                responseBodyBody.close();
                                throw th11;
                            } catch (Throwable th12) {
                                th11.addSuppressed(th12);
                                throw th11;
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        lj6Var = responseExecute;
                        Throwable th112 = th;
                        if (responseBodyBody != null) {
                        }
                    }
                } catch (Throwable th14) {
                    th = th14;
                    lj6Var = responseExecute;
                    Throwable th15 = th;
                    if (lj6Var != 0) {
                        throw th15;
                    }
                    try {
                        lj6Var.close();
                        throw th15;
                    } catch (Throwable th16) {
                        th15.addSuppressed(th16);
                        throw th15;
                    }
                }
            } catch (Throwable th17) {
                th = th17;
                Throwable th152 = th;
                if (lj6Var != 0) {
                }
            }
        } finally {
            this.b.remove(str);
        }
    }

    public final /* synthetic */ udd j(final String str, final boolean z, final boolean z2, final lj6 lj6Var) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ii6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.i(lj6Var, str, z, z2, addVar);
            }
        });
    }

    public ui6() {
        this.b = new ConcurrentHashMap();
        this.a = new OkHttpClient();
    }
}
