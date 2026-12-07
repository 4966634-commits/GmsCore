package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.text.format.Formatter;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* loaded from: classes8.dex */
public final class hp7 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;

    static {
        String str;
        if (i1f.c()) {
            str = "/" + Environment.DIRECTORY_DCIM + "/Camera";
        } else {
            str = "/" + Environment.DIRECTORY_DOWNLOADS + "/SportHealth/LocalShare/";
        }
        a = str;
        String str2 = jf8.a().getFilesDir() + "/band";
        b = str2;
        c = str2 + "/ota";
        String str3 = str2 + "/dial";
        d = str3;
        e = str2 + "/report";
        f = str3 + "/bmp";
        StringBuilder sb = new StringBuilder();
        File externalFilesDir = jf8.a().getExternalFilesDir(null);
        Objects.requireNonNull(externalFilesDir);
        sb.append(externalFilesDir.getPath());
        sb.append("/seedlingcard");
        g = sb.toString();
        h = jf8.a().getFilesDir() + "/device_ota";
    }

    public static void a(File file, ZipOutputStream zipOutputStream, byte[] bArr) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return;
                }
                zipOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e3) {
            e = e3;
            fileInputStream2 = fileInputStream;
            f2b.g("FileUtil", "addToZip error " + e.getMessage());
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
            }
            throw th;
        }
    }

    public static boolean b(String str, String str2) throws IOException {
        f2b.c("FileUtil", "cocyFile() called with: source = [" + str + "], target = [" + str2 + "]");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            if (!file.exists()) {
                return false;
            }
            File file2 = new File(str2);
            if (file2.exists()) {
                return false;
            }
            File parentFile = file2.getParentFile();
            if (!parentFile.exists() && !parentFile.mkdirs()) {
                return false;
            }
            try {
                if (!file2.createNewFile()) {
                    return false;
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i <= 0) {
                                bufferedOutputStream.flush();
                                bufferedInputStream.close();
                                bufferedOutputStream.close();
                                return true;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                        }
                    } finally {
                    }
                } finally {
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static File c(String str, int i) {
        File file = new File(k(i) + "/" + str + "/");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File d(String str, String str2, int i) {
        return new File(c(str, i), str2);
    }

    public static File e(String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static File f(String str, String str2, String str3, int i) {
        return d(str, m(str2, str3), i);
    }

    public static File g(String str, String str2, String str3) {
        String strM = m(str2, str3);
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, strM);
    }

    public static void h(String str) {
        if (str == null) {
            return;
        }
        try {
            new File(str).delete();
        } catch (Throwable th) {
            f2b.g("FileUtil", "deleteFile e: " + th);
        }
    }

    public static void i(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                file.delete();
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    i(file2);
                }
                file2.delete();
            }
        }
        file.delete();
    }

    public static String j() {
        return i1f.c() ? jf8.a().getFilesDir().getPath() : k(7);
    }

    public static String k(int i) {
        return (Environment.getExternalStorageState().equals("mounted") && zde.j(i, "android.permission.WRITE_EXTERNAL_STORAGE")) ? Environment.getExternalStorageDirectory().getPath() : jf8.a().getFilesDir().getPath();
    }

    public static String l(String str) {
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(iLastIndexOf + 1);
    }

    public static String m(String str, String str2) {
        return p(str) + "." + str2;
    }

    public static String n() {
        return jf8.a().getFilesDir().getPath();
    }

    public static File o(String str) {
        return new File(jf8.a().getFilesDir(), str);
    }

    public static String p(String str) {
        return new SimpleDateFormat("'" + str + "'_yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
    }

    public static String q(File file) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        bufferedReader2.close();
                        return sb.toString();
                    }
                    sb.append(line);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0047: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:14:0x0047 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable, java.io.InputStreamReader, java.io.Reader] */
    public static String r(String str) throws Throwable {
        FileInputStream fileInputStream;
        Closeable closeable;
        BufferedReader bufferedReader;
        Closeable closeable2;
        f2b.c("FileUtil", "readString " + str);
        ?? file = new File(str);
        Closeable closeable3 = null;
        if (!file.exists()) {
            f2b.v("FileUtil", "[readString] file == null");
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
                                    qoh.a(bufferedReader);
                                    qoh.a(file);
                                    qoh.a(fileInputStream);
                                    return string;
                                }
                                sb.append(line);
                            } catch (Exception e2) {
                                e = e2;
                                closeable = file;
                                f2b.v("FileUtil", "[readString] Exception " + e.getMessage());
                                qoh.a(bufferedReader);
                                qoh.a(closeable);
                                qoh.a(fileInputStream);
                                return null;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        bufferedReader = null;
                        closeable = file;
                    } catch (Throwable th) {
                        th = th;
                        qoh.a(closeable3);
                        qoh.a(file);
                        qoh.a(fileInputStream);
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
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
        } catch (Exception e5) {
            e = e5;
            closeable = null;
            fileInputStream = null;
            bufferedReader = null;
        } catch (Throwable th4) {
            th = th4;
            file = 0;
            fileInputStream = null;
        }
    }

    public static void s(File file) {
        MediaScannerConnection.scanFile(jf8.a(), new String[]{Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getPath()}, null, null);
        String str = Build.BRAND;
        if (str == null || !str.toLowerCase().contains("huawei")) {
            return;
        }
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file));
        jf8.a().sendBroadcast(intent);
    }

    public static File t(Bitmap bitmap, Bitmap.CompressFormat compressFormat, String str, String str2, int i) throws IOException {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File fileE = e(str, str2);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileE);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                try {
                    bitmap.compress(compressFormat, i, bufferedOutputStream);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            f2b.g("FileUtil", "saveBitmap ioexception:" + e2.getMessage());
        }
        s(fileE);
        return fileE;
    }

    public static File u(Bitmap bitmap, String str, int i, boolean z) throws IOException {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        File fileG = z ? g(str, "DOWN_LOAD", "jpg") : f(str, "DOWN_LOAD", "jpg", 1);
        try {
            fileOutputStream = new FileOutputStream(fileG);
            try {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
            } finally {
            }
        } catch (IOException e2) {
            f2b.g("FileUtil", "saveBitmap ioexception:" + e2.getMessage());
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, i, bufferedOutputStream);
            bufferedOutputStream.close();
            fileOutputStream.close();
            s(fileG);
            return fileG;
        } finally {
        }
    }

    public static String v(long j) {
        return Formatter.formatFileSize(jf8.a(), j);
    }

    public static String w(File file) {
        return v(file.length());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File x(Uri uri) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        FileOutputStream fileOutputStream2;
        InputStream inputStream2 = null;
        try {
            f2b.g("UriToFile", "uri " + uri);
            ContentResolver contentResolver = jf8.b().getContentResolver();
            String type = contentResolver.getType(uri);
            if (type == null) {
                f2b.g("UriToFile", "mimeType null");
                return null;
            }
            String strSubstring = type.substring(type.lastIndexOf(47) + 1);
            File file = new File(jf8.a().getCacheDir(), "temp/uri_file_" + uri.hashCode() + "." + strSubstring);
            if (file.exists()) {
                f2b.g("UriToFile", "file.exists() " + file.getName());
                return file;
            }
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                file.mkdirs();
            } else if (!parentFile.exists()) {
                parentFile.mkdir();
            }
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                if (inputStreamOpenInputStream == null) {
                    f2b.g("UriToFile", "openInputStream null");
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                            return null;
                        } catch (IOException e2) {
                            f2b.h("UriToFile", "Error closing input stream", e2);
                        }
                    }
                    return null;
                }
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                    fileOutputStream.flush();
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e3) {
                        f2b.h("UriToFile", "Error closing input stream", e3);
                    }
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                        f2b.h("UriToFile", "Error closing output stream", e4);
                    }
                    return file;
                } catch (Exception e5) {
                    inputStream = inputStreamOpenInputStream;
                    e = e5;
                    fileOutputStream2 = fileOutputStream;
                    try {
                        f2b.h("UriToFile", "Error converting uri to file", e);
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e6) {
                                f2b.h("UriToFile", "Error closing input stream", e6);
                            }
                        }
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.close();
                            } catch (IOException e7) {
                                f2b.h("UriToFile", "Error closing output stream", e7);
                            }
                        }
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        inputStream2 = inputStream;
                        fileOutputStream = fileOutputStream2;
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e8) {
                                f2b.h("UriToFile", "Error closing input stream", e8);
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e9) {
                            f2b.h("UriToFile", "Error closing output stream", e9);
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    inputStream2 = inputStreamOpenInputStream;
                    th = th2;
                    if (inputStream2 != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                }
            } catch (Exception e10) {
                inputStream = inputStreamOpenInputStream;
                e = e10;
                fileOutputStream2 = null;
            } catch (Throwable th3) {
                inputStream2 = inputStreamOpenInputStream;
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            inputStream = null;
            fileOutputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static boolean y(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(new File(str));
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            fileOutputStream.write(str2.getBytes(Charset.defaultCharset()));
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e3) {
                f2b.g("FileUtil", e3.getMessage());
                return true;
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            f2b.g("FileUtil", e.getMessage());
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (IOException e5) {
                f2b.g("FileUtil", e5.getMessage());
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e6) {
                    f2b.g("FileUtil", e6.getMessage());
                }
            }
            throw th;
        }
    }

    public static void z(List<File> list, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        ZipOutputStream zipOutputStream;
        byte[] bArr = new byte[1024];
        ZipOutputStream zipOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(str);
            try {
                try {
                    zipOutputStream = new ZipOutputStream(fileOutputStream);
                } catch (IOException e2) {
                    e = e2;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                for (File file : list) {
                    if (file.isFile()) {
                        a(file, zipOutputStream, bArr);
                    }
                }
                zipOutputStream.close();
                fileOutputStream.close();
            } catch (IOException e3) {
                e = e3;
                zipOutputStream2 = zipOutputStream;
                f2b.g("FileUtil", "zipFiles error " + e.getMessage());
                if (zipOutputStream2 != null) {
                    zipOutputStream2.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
                zipOutputStream2 = zipOutputStream;
                if (zipOutputStream2 != null) {
                    zipOutputStream2.close();
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }
}
