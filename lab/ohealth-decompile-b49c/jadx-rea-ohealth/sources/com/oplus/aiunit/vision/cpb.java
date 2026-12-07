package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

@SuppressLint({"ObsoleteSdkInt"})
/* loaded from: classes8.dex */
public class cpb {
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        com.oplus.aiunit.vision.f2b.o("MediaFileUtil", "calculate total file size, inputStream is null");
     */
    @RequiresApi(api = 29)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long a(dn7 dn7Var) throws Throwable {
        f2b.o("MediaFileUtil", "calculate total file size from file begin");
        Cursor cursorD = d(dn7Var);
        long jAvailable = 0;
        if (cursorD == null || cursorD.getCount() == 0) {
            f2b.o("MediaFileUtil", "calculate total file size, cursor is null or cursor's count is 0");
            qoh.a(cursorD);
            return 0L;
        }
        f2b.c("MediaFileUtil", "calculate total file size cursor count : " + cursorD.getCount());
        ContentResolver contentResolver = jf8.a().getContentResolver();
        InputStream inputStream = null;
        InputStream inputStreamOpenInputStream = null;
        while (true) {
            try {
                if (!cursorD.moveToNext()) {
                    break;
                }
                qoh.a(inputStreamOpenInputStream);
                try {
                    try {
                        inputStreamOpenInputStream = contentResolver.openInputStream(ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cursorD.getInt(cursorD.getColumnIndexOrThrow("_id"))));
                        if (inputStreamOpenInputStream == null) {
                            break;
                        }
                        jAvailable += inputStreamOpenInputStream.available();
                        f2b.o("MediaFileUtil", "calculate total file size end");
                    } catch (Throwable th) {
                        th = th;
                        qoh.a(inputStream);
                        qoh.a(cursorD);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    f2b.g("MediaFileUtil", "calculate total file size occur io exception, message: " + e.getMessage());
                    qoh.a(inputStream);
                    qoh.a(cursorD);
                    return jAvailable;
                }
            } catch (IOException e2) {
                e = e2;
                inputStream = inputStreamOpenInputStream;
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpenInputStream;
                qoh.a(inputStream);
                qoh.a(cursorD);
                throw th;
            }
        }
        qoh.a(inputStreamOpenInputStream);
        qoh.a(cursorD);
        return jAvailable;
    }

    @RequiresApi(api = 29)
    public static int b(dn7 dn7Var) {
        int iB = c(dn7Var).b();
        f2b.o("MediaFileUtil", "delete file success, count:" + iB);
        return iB;
    }

    @RequiresApi(api = 29)
    public static bpb c(dn7 dn7Var) {
        f2b.o("MediaFileUtil", "get media file begin");
        return xl7.a(MediaStore.Downloads.class, dn7Var);
    }

    @RequiresApi(api = 29)
    public static Cursor d(dn7 dn7Var) {
        f2b.o("MediaFileUtil", "query message cursor begin");
        return c(dn7Var).e();
    }

    @RequiresApi(api = 29)
    public static void e(dn7 dn7Var, InputStream inputStream) {
        FileOutputStream fileOutputStream;
        Throwable th;
        f2b.o("MediaFileUtil", "save pdf file begin");
        Uri uriA = c(dn7Var).a();
        if (uriA == null) {
            f2b.o("MediaFileUtil", "save pdf file, uri is null");
            return;
        }
        ParcelFileDescriptor parcelFileDescriptorC = bpb.c(uriA);
        if (parcelFileDescriptorC == null) {
            f2b.o("MediaFileUtil", "save pdf file, file descriptor is null");
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(parcelFileDescriptorC.getFileDescriptor());
            try {
                f(inputStream, fileOutputStream);
                f2b.o("MediaFileUtil", "create pdf file end");
                try {
                    fileOutputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    parcelFileDescriptorC.close();
                } catch (IOException unused) {
                    f2b.g("MediaFileUtil", "save pdf file, close resource occur io exception");
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                        f2b.g("MediaFileUtil", "save pdf file, close resource occur io exception");
                        throw th;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                parcelFileDescriptorC.close();
                throw th;
            }
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
        }
    }

    public static OutputStream f(InputStream inputStream, OutputStream outputStream) throws IOException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        outputStream.flush();
                        bufferedInputStream.close();
                        return outputStream;
                    }
                    outputStream.write(bArr, 0, i);
                }
            } finally {
            }
        } catch (IOException unused) {
            return outputStream;
        }
    }
}
