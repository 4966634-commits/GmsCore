package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes7.dex */
public class gp7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0072: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:23:0x0072 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Closeable, java.io.FileInputStream, java.io.InputStream] */
    public static String a(String str, String str2) throws Throwable {
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2;
        BufferedReader bufferedReader2;
        Closeable closeable3;
        BufferedReader bufferedReader3;
        SdkDebugLog.d("FileUtil", "[readFile] pathName = " + str + " fileName = " + ((String) str2));
        Closeable closeable4 = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        ?? file = new File(str);
        if (!file.exists()) {
            SdkDebugLog.d("FileUtil", "[readFile] !pkgDir.exists return");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                File file2 = new File((File) file, (String) str2);
                if (!file2.exists()) {
                    qt9.a(null, "FileUtil");
                    qt9.a(null, "FileUtil");
                    qt9.a(null, "FileUtil");
                    return null;
                }
                str2 = new FileInputStream(file2);
                try {
                    file = new InputStreamReader(str2);
                    try {
                        bufferedReader2 = new BufferedReader(file);
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    String string = sb.toString();
                                    SdkDebugLog.d("FileUtil", "[readFile] --> str " + string);
                                    qt9.a(bufferedReader2, "FileUtil");
                                    qt9.a(file, "FileUtil");
                                    qt9.a(str2, "FileUtil");
                                    return string;
                                }
                                sb.append(line);
                            } catch (IOException e) {
                                e = e;
                                bufferedReader3 = file;
                                closeable3 = str2;
                                SdkDebugLog.e("FileUtil", "[readFile] --> " + e.getMessage());
                                qt9.a(bufferedReader2, "FileUtil");
                                qt9.a(bufferedReader3, "FileUtil");
                                qt9.a(closeable3, "FileUtil");
                                return null;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader2 = null;
                        bufferedReader3 = file;
                        closeable3 = str2;
                    } catch (Throwable th) {
                        th = th;
                        qt9.a(closeable4, "FileUtil");
                        qt9.a(file, "FileUtil");
                        qt9.a(str2, "FileUtil");
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    bufferedReader = null;
                    closeable = str2;
                    bufferedReader2 = bufferedReader;
                    bufferedReader3 = bufferedReader;
                    closeable3 = closeable;
                    SdkDebugLog.e("FileUtil", "[readFile] --> " + e.getMessage());
                    qt9.a(bufferedReader2, "FileUtil");
                    qt9.a(bufferedReader3, "FileUtil");
                    qt9.a(closeable3, "FileUtil");
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    file = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                closeable4 = closeable2;
            }
        } catch (IOException e4) {
            e = e4;
            closeable = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            str2 = 0;
            file = 0;
        }
    }
}
