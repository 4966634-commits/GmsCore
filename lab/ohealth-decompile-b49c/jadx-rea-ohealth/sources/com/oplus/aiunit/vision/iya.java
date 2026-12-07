package com.oplus.aiunit.vision;

import com.google.gson.Gson;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;

/* loaded from: classes2.dex */
public class iya {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.Object] */
    public static <T> T a(String str, Type type) throws Throwable {
        FileInputStream fileInputStream;
        T t;
        InputStreamReader inputStreamReader;
        Gson gson = new Gson();
        ?? r2 = (T) null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                } catch (Exception e) {
                    e = e;
                    t = null;
                    r2 = r2;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            t = null;
            fileInputStream = null;
            r2 = r2;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            r2 = (T) gson.fromJson(inputStreamReader, type);
            inputStreamReader.close();
            fileInputStream.close();
            ot9.a(inputStreamReader, "LocalFileUtil");
            ot9.a(fileInputStream, "LocalFileUtil");
            return r2;
        } catch (Exception e3) {
            e = e3;
            T t2 = r2;
            boolean z = (T) inputStreamReader;
            t = t2;
            r2 = z;
            hnp.b("LocalFileUtil", "[getLocalConfigRes] error=" + e.getMessage());
            ot9.a((Closeable) r2, "LocalFileUtil");
            ot9.a(fileInputStream, "LocalFileUtil");
            return t;
        } catch (Throwable th3) {
            th = th3;
            r2 = (T) inputStreamReader;
            ot9.a(r2, "LocalFileUtil");
            ot9.a(fileInputStream, "LocalFileUtil");
            throw th;
        }
    }
}
