package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class lp7 {
    public static final String a = Environment.getExternalStorageDirectory() + "/SportHealth/WatchFace";
    public static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static void a(Context context, String str, String str2) throws Throwable {
        String str3;
        hnp.a("FileUtils", "[copyAssetsFiles] assetPath " + str + " savePath " + str2);
        try {
            String[] list = context.getResources().getAssets().list(str);
            hnp.a("FileUtils", "[copyAssetsFiles] fileNames " + Arrays.toString(list));
            if (list == null || list.length <= 0) {
                c(context, str, str2);
                return;
            }
            for (String str4 : list) {
                if (TextUtils.isEmpty(str) || "/".equals(str)) {
                    str3 = str4;
                } else if (str.endsWith("/")) {
                    str3 = str + str4;
                } else {
                    str3 = str + "/" + str4;
                }
                a(context, str3, str2 + "/" + str4);
            }
        } catch (Exception e) {
            hnp.b("FileUtils", "[copyAssetsFiles] Exception " + e.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5 A[Catch: IOException -> 0x00b1, TRY_LEAVE, TryCatch #4 {IOException -> 0x00b1, blocks: (B:40:0x00ad, B:44:0x00b5), top: B:50:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        StringBuilder sb;
        hnp.a("FileUtils", "[copyAssetsToDst] srcPath " + str + " dstPath " + str2);
        InputStream inputStream = null;
        try {
            File file = new File(str2);
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        inputStreamOpen.close();
                        fileOutputStream.close();
                        try {
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            return;
                        } catch (IOException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("[copyAssetsToDst]IOException ");
                            sb.append(e.getMessage());
                            hnp.b("FileUtils", sb.toString());
                            return;
                        }
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Exception e3) {
                e = e3;
                inputStream = inputStreamOpen;
                try {
                    hnp.b("FileUtils", "[copyAssetsToDst]Exception " + e.getMessage());
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            e = e4;
                            sb = new StringBuilder();
                            sb.append("[copyAssetsToDst]IOException ");
                            sb.append(e.getMessage());
                            hnp.b("FileUtils", sb.toString());
                            return;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e5) {
                            hnp.b("FileUtils", "[copyAssetsToDst]IOException " + e5.getMessage());
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0099 A[Catch: IOException -> 0x0095, TRY_LEAVE, TryCatch #1 {IOException -> 0x0095, blocks: (B:40:0x0091, B:44:0x0099), top: B:48:0x0091 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(Context context, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        StringBuilder sb;
        InputStream inputStream = null;
        try {
            File file = new File(str2);
            InputStream inputStreamOpen = context.getAssets().open(str);
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            try {
                                inputStreamOpen.close();
                                fileOutputStream.close();
                                return;
                            } catch (IOException e) {
                                e = e;
                                sb = new StringBuilder();
                                sb.append("[copyAssetsToDst]IOException ");
                                sb.append(e.getMessage());
                                hnp.b("FileUtils", sb.toString());
                                return;
                            }
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (Exception e2) {
                    e = e2;
                    inputStream = inputStreamOpen;
                    try {
                        hnp.b("FileUtils", "[copyAssetsToDst]Exception " + e.getMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("[copyAssetsToDst]IOException ");
                                sb.append(e.getMessage());
                                hnp.b("FileUtils", sb.toString());
                                return;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e4) {
                                hnp.b("FileUtils", "[copyAssetsToDst]IOException " + e4.getMessage());
                                throw th;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(String str, File file, boolean z) throws Throwable {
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
                        k(file);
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

    public static void e(String str, String str2, String[] strArr, boolean z) throws Exception {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        for (String str3 : strArr) {
            String str4 = File.separator;
            File file = str.endsWith(str4) ? new File(str + str3) : new File(str + str4 + str3);
            if (file.isDirectory()) {
                boolean zG = g(str + "/" + str3, str2 + "/" + str3, z);
                StringBuilder sb = new StringBuilder();
                sb.append("[copyFile] copeStatus ");
                sb.append(zG);
                hnp.a("FileUtils", sb.toString());
                if (!zG) {
                    throw new Exception("copyFolder error");
                }
            } else {
                if (!file.exists() || !file.isFile() || !file.canRead()) {
                    hnp.a("FileUtils", "[copyFile]  oldFile not exist ||ldFile not file ||oldFile cannot read");
                    throw new Exception("oldFile not exist ||ldFile not file ||oldFile cannot read");
                }
                if (!d(str2, file, z)) {
                    throw new Exception("copyFile error");
                }
            }
        }
    }

    public static boolean f(String str, String str2) {
        return g(str, str2, true);
    }

    public static boolean g(String str, String str2, boolean z) {
        hnp.a("FileUtils", "[copyFolder] copy from " + str + " to " + str2);
        try {
            File file = new File(str2);
            if (!file.exists() && !file.mkdirs()) {
                hnp.a("FileUtils", "copyFolder: cannot create directory.");
                return false;
            }
            File file2 = new File(str);
            e(str, str2, file2.list(), z);
            if (!z) {
                return true;
            }
            k(file2);
            return true;
        } catch (Exception e) {
            hnp.a("FileUtils", "copyFolder: cannot create directory.Exception " + e.getMessage());
            return false;
        }
    }

    public static Uri h(Context context, Uri uri, String str) throws IOException {
        File file = new File(hp7.n(), str);
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                if (inputStreamOpenInputStream == null) {
                    fileOutputStream.close();
                    if (inputStreamOpenInputStream == null) {
                        return null;
                    }
                    inputStreamOpenInputStream.close();
                    return null;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i <= 0) {
                            Uri uriForFile = FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".fileprovider", file);
                            fileOutputStream.close();
                            inputStreamOpenInputStream.close();
                            return uriForFile;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            hnp.g("FileUtils", "[covertLocalUri] --> error=" + e.getMessage());
            return null;
        }
    }

    public static void i(String str) throws IOException {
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

    public static void j(String str) {
        File file = new File(str);
        if (file.exists()) {
            hnp.a("FileUtils", "[delete] needDelFile = " + file + ", status = " + file.delete());
        }
    }

    public static void k(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        hnp.a("FileUtils", "[deleteFile]  delete " + file.delete());
    }

    public static String l(File file) throws NoSuchAlgorithmException, IOException {
        FileInputStream fileInputStream;
        byte[] bArr = new byte[1024];
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        } catch (OutOfMemoryError e2) {
            e = e2;
            fileInputStream = null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return q(messageDigest.digest());
                }
                messageDigest.update(bArr, 0, i);
            }
        } catch (Exception e3) {
            e = e3;
            f2b.g(NotificationCompat.CATEGORY_ERROR, "catch exception = " + e.getMessage());
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused) {
                    f2b.g("FileUtils", "excetion " + e);
                }
            }
            return null;
        } catch (OutOfMemoryError e4) {
            e = e4;
            f2b.g(NotificationCompat.CATEGORY_ERROR, "catch exception = " + e.getMessage());
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e5) {
                    f2b.g("FileUtils", "excetion " + e5);
                }
            }
            return null;
        }
    }

    public static String m(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("/")) {
            return null;
        }
        return str.split("/")[r2.length - 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String n(Context context, Uri uri) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        ?? r1 = 0;
        string = null;
        String string = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        }
                    } catch (Exception e) {
                        exc = e;
                        hnp.b("FileUtils", "[getPathFromUri] --> error=" + exc.getMessage());
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return string;
            } catch (Throwable th2) {
                th = th2;
                r1 = context;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public static JSONObject o(String str, String str2, String str3) {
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
                ot9.a(null, "FileUtils");
                ot9.a(null, "FileUtils");
                ot9.a(null, "FileUtils");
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
                ot9.a(bufferedReader, "FileUtils");
                ot9.a(inputStreamReader, "FileUtils");
                ot9.a(fileInputStream, "FileUtils");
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
                                ot9.a(bufferedReader, "FileUtils");
                                ot9.a(inputStreamReader, "FileUtils");
                                ot9.a(fileInputStream, "FileUtils");
                                return jSONObject;
                            }
                            sb.append(line);
                        } catch (Exception e2) {
                            e = e2;
                            bufferedReader = bufferedReader;
                            hnp.g("FileUtils", "[loadSdcardStyle] Exception " + e.getMessage());
                            ot9.a(bufferedReader, "FileUtils");
                            ot9.a(inputStreamReader, "FileUtils");
                            ot9.a(fileInputStream, "FileUtils");
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = bufferedReader;
                        ot9.a(closeable, "FileUtils");
                        ot9.a(inputStreamReader, "FileUtils");
                        ot9.a(fileInputStream, "FileUtils");
                        throw th;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = 0;
            } catch (Throwable th3) {
                th = th3;
                ot9.a(closeable, "FileUtils");
                ot9.a(inputStreamReader, "FileUtils");
                ot9.a(fileInputStream, "FileUtils");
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
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static void p(InputStream inputStream, File file) throws Throwable {
        ?? r7;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStream inputStream2;
        BufferedOutputStream bufferedOutputStream;
        IOException e;
        Closeable closeable;
        ?? fileOutputStream;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(inputStream);
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e2) {
                    bufferedOutputStream = null;
                    e = e2;
                    closeable = null;
                } catch (Throwable th2) {
                    r7 = 0;
                    th = th2;
                    inputStream2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
                r7 = file;
            }
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = bufferedInputStream.read(bArr);
                        if (i == -1) {
                            bufferedOutputStream.flush();
                            fileOutputStream.flush();
                            ot9.a(bufferedInputStream, "FileUtils");
                            ot9.a(fileOutputStream, "FileUtils");
                            ot9.a(bufferedOutputStream, "FileUtils");
                            return;
                        }
                        bufferedOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException e3) {
                    e = e3;
                    closeable = fileOutputStream;
                    hnp.b("FileUtils", e.getMessage());
                    ot9.a(bufferedInputStream, "FileUtils");
                    ot9.a(closeable, "FileUtils");
                    ot9.a(bufferedOutputStream, "FileUtils");
                }
            } catch (IOException e4) {
                e = e4;
                bufferedOutputStream = null;
                closeable = fileOutputStream;
            } catch (Throwable th4) {
                th = th4;
                r7 = 0;
                inputStream2 = fileOutputStream;
                ot9.a(bufferedInputStream, "FileUtils");
                ot9.a(inputStream2, "FileUtils");
                ot9.a(r7, "FileUtils");
                throw th;
            }
        } catch (IOException e5) {
            bufferedOutputStream = null;
            bufferedInputStream = null;
            e = e5;
            closeable = null;
        } catch (Throwable th5) {
            r7 = 0;
            bufferedInputStream = null;
            th = th5;
            inputStream2 = null;
        }
    }

    public static String q(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = b;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & 15]);
        }
        return sb.toString();
    }
}
