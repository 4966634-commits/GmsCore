package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.os.Environment;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class jp7 {
    public static final String a = Environment.getExternalStorageDirectory() + "/SportHealth/WatchFace";
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static /* synthetic */ void a(ComponentName componentName, String str, String str2, vki vkiVar) throws Throwable {
        BufferedWriter bufferedWriter;
        Throwable th;
        FileWriter fileWriter;
        Exception e;
        if (jf8.a() == null) {
            vkiVar.onError(new Throwable("applicationContext==null"));
            return;
        }
        if (componentName == null) {
            vkiVar.onError(new Throwable("componentName==null"));
            return;
        }
        File file = new File(str, componentName.getPackageName());
        if (!(file.exists() ? true : file.mkdirs())) {
            vkiVar.onError(new Throwable("package dir not exist"));
            return;
        }
        try {
            fileWriter = new FileWriter(new File(file, componentName.getClassName() + ".json"), false);
        } catch (Exception e2) {
            bufferedWriter = null;
            e = e2;
            fileWriter = null;
        } catch (Throwable th2) {
            bufferedWriter = null;
            th = th2;
            fileWriter = null;
        }
        try {
            bufferedWriter = new BufferedWriter(fileWriter);
            try {
                try {
                    bufferedWriter.write(str2);
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    fileWriter.close();
                } catch (Exception e3) {
                    e = e3;
                    hnp.b("FileUtils", "[saveStyleInfo] --> " + e.getMessage());
                    pt9.a(bufferedWriter, "FileUtils");
                    pt9.a(fileWriter, "FileUtils");
                    vkiVar.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th3) {
                th = th3;
                pt9.a(bufferedWriter, "FileUtils");
                pt9.a(fileWriter, "FileUtils");
                throw th;
            }
        } catch (Exception e4) {
            bufferedWriter = null;
            e = e4;
        } catch (Throwable th4) {
            bufferedWriter = null;
            th = th4;
            pt9.a(bufferedWriter, "FileUtils");
            pt9.a(fileWriter, "FileUtils");
            throw th;
        }
        pt9.a(bufferedWriter, "FileUtils");
        pt9.a(fileWriter, "FileUtils");
        vkiVar.onSuccess(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(String str, File file) throws IOException {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(str + "/" + file.getName());
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable unused) {
                fileOutputStream = null;
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.flush();
            h(file);
            try {
                fileInputStream.close();
            } catch (IOException e3) {
                hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e3.getMessage());
            }
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e4) {
                hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e4.getMessage());
                return true;
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream2 = fileInputStream;
            try {
                hnp.a("FileUtils", "[copyFile]  Exception " + e.getMessage());
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e6) {
                        hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e6.getMessage());
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e7) {
                        hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e7.getMessage());
                    }
                }
                return false;
            } catch (Throwable unused3) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e8) {
                        hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e8.getMessage());
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e9) {
                        hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e9.getMessage());
                    }
                }
                return false;
            }
        } catch (Throwable unused4) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
            }
            if (fileOutputStream != null) {
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str, File file, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(str + "/" + file.getName());
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    if (z) {
                        h(file);
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException e) {
                        hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e.getMessage());
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e2) {
                        hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e2.getMessage());
                    }
                    return true;
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = fileInputStream2;
                    try {
                        hnp.a("FileUtils", "[copyFile]  Exception " + e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                                hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e4.getMessage());
                            }
                        }
                        if (fileOutputStream == null) {
                            return false;
                        }
                        try {
                            fileOutputStream.close();
                            return false;
                        } catch (IOException e5) {
                            hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e5.getMessage());
                            return false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e6) {
                                hnp.a("FileUtils", "[copyFile]  fileInputStream IOException " + e6.getMessage());
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            hnp.a("FileUtils", "[copyFile]  fileOutputStream IOException " + e7.getMessage());
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void d(String str, String str2, String[] strArr) throws Exception {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str3 : strArr) {
            String str4 = File.separator;
            File file = str.endsWith(str4) ? new File(str + str3) : new File(str + str4 + str3);
            if (file.isDirectory()) {
                boolean zE = e(str + "/" + str3, str2 + "/" + str3);
                StringBuilder sb = new StringBuilder();
                sb.append("[copyFile] copeStatus ");
                sb.append(zE);
                hnp.a("FileUtils", sb.toString());
                if (!zE) {
                    throw new Exception("copyFolder error");
                }
            } else {
                if (!file.exists() || !file.isFile() || !file.canRead()) {
                    hnp.a("FileUtils", "[copyFile]  oldFile not exist ||ldFile not file ||oldFile cannot read");
                    throw new Exception("oldFile not exist ||ldFile not file ||oldFile cannot read");
                }
                if (!b(str2, file)) {
                    throw new Exception("copyFile error");
                }
            }
        }
    }

    public static boolean e(String str, String str2) {
        hnp.a("FileUtils", "[copyFolder] copy from " + str + " to " + str2);
        try {
            File file = new File(str2);
            if (!file.exists() && !file.mkdirs()) {
                hnp.a("FileUtils", "copyFolder: cannot create directory.");
                return false;
            }
            File file2 = new File(str);
            d(str, str2, file2.list());
            h(file2);
            return true;
        } catch (Exception e) {
            hnp.a("FileUtils", "copyFolder: cannot create directory.Exception " + e.getMessage());
            return false;
        }
    }

    public static void f(String str) throws IOException {
        File file = new File(str + "/.nomedia");
        if (file.exists()) {
            return;
        }
        try {
            file.createNewFile();
        } catch (Exception e) {
            hnp.b("FileUtils", "[createIgnoreMediaFile] --> e=" + e.getMessage());
        }
    }

    public static void g(String str) {
        File file = new File(str);
        if (file.exists()) {
            hnp.d("FileUtils", "[delete] needDelFile = " + file + ", status = " + file.delete());
        }
    }

    public static void h(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        hnp.a("FileUtils", "[deleteFile]  delete " + file.delete());
    }

    public static String i(File file) throws Throwable {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            fileInputStream.close();
                            String strO = o(messageDigest.digest());
                            pt9.a(fileInputStream, "FileUtils");
                            return strO;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                } catch (Exception | OutOfMemoryError unused) {
                    pt9.a(fileInputStream, "FileUtils");
                    pt9.a(fileInputStream, "FileUtils");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                pt9.a(fileInputStream2, "FileUtils");
                throw th;
            }
        } catch (Exception | OutOfMemoryError unused2) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            pt9.a(fileInputStream2, "FileUtils");
            throw th;
        }
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("/")) {
            return null;
        }
        return str.split("/")[r2.length - 1];
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static JSONObject l(String str, String str2, String str3) throws Throwable {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        ?? bufferedReader;
        File file = new File(str, str2);
        Closeable closeable = null;
        if (!file.exists()) {
            hnp.g("FileUtils", "[loadSdcardStyle] pkgDir == null");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            File file2 = new File(file, str3 + ".json");
            if (!file2.exists()) {
                hnp.g("FileUtils", "[loadSdcardStyle] styleFile == null");
                pt9.a(null, "FileUtils");
                pt9.a(null, "FileUtils");
                pt9.a(null, "FileUtils");
                return null;
            }
            fileInputStream = new FileInputStream(file2);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
            } catch (Exception e) {
                e = e;
                inputStreamReader = null;
                bufferedReader = inputStreamReader;
                hnp.g("FileUtils", "[loadSdcardStyle] Exception " + e.getMessage());
                pt9.a(bufferedReader, "FileUtils");
                pt9.a(inputStreamReader, "FileUtils");
                pt9.a(fileInputStream, "FileUtils");
                return null;
            } catch (Throwable th) {
                th = th;
                inputStreamReader = null;
            }
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                JSONObject jSONObject = new JSONObject(sb.toString());
                                pt9.a(bufferedReader, "FileUtils");
                                pt9.a(inputStreamReader, "FileUtils");
                                pt9.a(fileInputStream, "FileUtils");
                                return jSONObject;
                            }
                            sb.append(line);
                        } catch (Exception e2) {
                            e = e2;
                            bufferedReader = bufferedReader;
                            hnp.g("FileUtils", "[loadSdcardStyle] Exception " + e.getMessage());
                            pt9.a(bufferedReader, "FileUtils");
                            pt9.a(inputStreamReader, "FileUtils");
                            pt9.a(fileInputStream, "FileUtils");
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = bufferedReader;
                        pt9.a(closeable, "FileUtils");
                        pt9.a(inputStreamReader, "FileUtils");
                        pt9.a(fileInputStream, "FileUtils");
                        throw th;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = 0;
            } catch (Throwable th3) {
                th = th3;
                pt9.a(closeable, "FileUtils");
                pt9.a(inputStreamReader, "FileUtils");
                pt9.a(fileInputStream, "FileUtils");
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            fileInputStream = null;
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            inputStreamReader = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0047: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:14:0x0047 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    public static String m(String str) throws Throwable {
        FileInputStream fileInputStream;
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2;
        hnp.a("FileUtils", "readString " + str);
        ?? file = new File(str);
        Closeable closeable3 = null;
        if (!file.exists()) {
            hnp.g("FileUtils", "[readString] file == null");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                fileInputStream = new FileInputStream((File) file);
                try {
                    file = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(file);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    String string = sb.toString();
                                    pt9.a(bufferedReader, "FileUtils");
                                    pt9.a(file, "FileUtils");
                                    pt9.a(fileInputStream, "FileUtils");
                                    return string;
                                }
                                sb.append(line);
                            } catch (Exception e) {
                                e = e;
                                closeable = file;
                                hnp.g("FileUtils", "[readString] Exception " + e.getMessage());
                                pt9.a(bufferedReader, "FileUtils");
                                pt9.a(closeable, "FileUtils");
                                pt9.a(fileInputStream, "FileUtils");
                                return null;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedReader = null;
                        closeable = file;
                    } catch (Throwable th) {
                        th = th;
                        pt9.a(closeable3, "FileUtils");
                        pt9.a(file, "FileUtils");
                        pt9.a(fileInputStream, "FileUtils");
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    closeable = null;
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    file = 0;
                }
            } catch (Throwable th3) {
                th = th3;
                closeable3 = closeable2;
            }
        } catch (Exception e4) {
            e = e4;
            closeable = null;
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            file = 0;
            fileInputStream = null;
        }
    }

    public static void n(final ComponentName componentName, final String str, final String str2, eli<Boolean> eliVar) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.ip7
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                jp7.a(componentName, str2, str, vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(eliVar);
    }

    public static String o(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = b;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }

    public static boolean p(String str, String str2, String str3, int i) throws Throwable {
        if (!k(str2)) {
            return false;
        }
        return hnh.m(str).t("sp_tag_res_md5" + str3 + i).equalsIgnoreCase(i(new File(str2)));
    }
}
