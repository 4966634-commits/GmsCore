package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes12.dex */
public class u6b {
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    public static byte[] a(String str) throws Throwable {
        ?? IsFile;
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists() || (IsFile = file.isFile()) == 0 || file.length() <= 0) {
            r6p.b("MD5Util", "getMD5: input file check error");
            return null;
        }
        try {
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = IsFile;
            }
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    byte[] bArr = new byte[1048576];
                    for (int i = fileInputStream.read(bArr); i > 0; i = fileInputStream.read(bArr)) {
                        messageDigest.update(bArr, 0, i);
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    try {
                        fileInputStream.close();
                        return bArrDigest;
                    } catch (IOException e) {
                        r6p.b("MD5Util", "IOException: " + e.getMessage());
                        return bArrDigest;
                    }
                } catch (IOException e2) {
                    e = e2;
                    r6p.b("MD5Util", "getMD5: IOException " + e.getMessage());
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e3) {
                            r6p.b("MD5Util", "IOException: " + e3.getMessage());
                        }
                    }
                    return null;
                }
            } catch (IOException e4) {
                e = e4;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e5) {
                        r6p.b("MD5Util", "IOException: " + e5.getMessage());
                    }
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException unused) {
            r6p.b("MD5Util", "getMD5: can not get MD5 MessageDigest");
            return null;
        }
    }

    public static byte[] b(Context context, Uri uri) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            try {
                InputStream inputStreamOpenInputStream = context.getApplicationContext().getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    if (inputStreamOpenInputStream == null) {
                        return null;
                    }
                    inputStreamOpenInputStream.close();
                    return null;
                }
                try {
                    byte[] bArr = new byte[1048576];
                    for (int i = inputStreamOpenInputStream.read(bArr); i > 0; i = inputStreamOpenInputStream.read(bArr)) {
                        messageDigest.update(bArr, 0, i);
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    inputStreamOpenInputStream.close();
                    return bArrDigest;
                } finally {
                }
            } catch (Exception e) {
                r6p.b("MD5Util", "getMD5: IOException " + e.getMessage());
                return null;
            }
        } catch (NoSuchAlgorithmException unused) {
            r6p.b("MD5Util", "getMD5: can not get MD5 MessageDigest");
            return null;
        }
    }
}
