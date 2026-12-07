package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.Call;
import okhttp3.OkHttpClient;

/* loaded from: classes2.dex */
public class gya {
    public final OkHttpClient a;
    public final HashMap<String, Call> b;

    public class a implements odd<Float> {
        public final /* synthetic */ nj6 a;

        public a(nj6 nj6Var) {
            this.a = nj6Var;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Float> addVar) throws Exception {
            FileInputStream fileInputStream;
            hnp.a("LocalDownLoadUtils", "download " + this.a);
            String strC = this.a.c();
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    File file = new File(this.a.b());
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, this.a.a());
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    fileInputStream = new FileInputStream(strC);
                    try {
                        addVar.onNext(Float.valueOf(50.0f));
                        byte[] bArr = new byte[2048];
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                        while (true) {
                            try {
                                int i = fileInputStream.read(bArr);
                                if (i == -1) {
                                    fileOutputStream2.flush();
                                    addVar.onNext(Float.valueOf(100.0f));
                                    addVar.onComplete();
                                    gya.this.c(fileOutputStream2);
                                    gya.this.c(fileInputStream);
                                    return;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            } catch (Exception e) {
                                e = e;
                                fileOutputStream = fileOutputStream2;
                                hnp.b("LocalDownLoadUtils", "[subscribe] --> error=" + e.getMessage());
                                gya.this.c(fileOutputStream);
                                gya.this.c(fileInputStream);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                                gya.this.c(fileOutputStream);
                                gya.this.c(fileInputStream);
                                throw th;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        }
    }

    public static class b {
        public static gya a = new gya();
    }

    public static gya e() {
        return b.a;
    }

    public final void c(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public ocd<Float> d(String str, String str2, String str3) {
        return ocd.d0(new nj6(str, str2, str3)).N(new g98() { // from class: com.oplus.aiunit.vision.fya
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.f((nj6) obj);
            }
        });
    }

    public final /* synthetic */ udd f(nj6 nj6Var) throws Throwable {
        return ocd.q(new a(nj6Var));
    }

    public gya() {
        this.b = new HashMap<>();
        this.a = new OkHttpClient();
    }
}
