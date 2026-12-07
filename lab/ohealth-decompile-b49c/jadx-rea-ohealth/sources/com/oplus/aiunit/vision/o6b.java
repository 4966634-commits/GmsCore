package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class o6b {
    public static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
        }
        return stringBuffer.toString();
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            f2b.g("MD5Util", "string is null!");
            return "";
        }
        try {
            return a(MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    public static String c(File file) throws IOException {
        String string = "";
        if (!file.exists()) {
            return "";
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                int iCeil = (int) Math.ceil(size / 2.147483647E9d);
                MappedByteBuffer[] mappedByteBufferArr = new MappedByteBuffer[iCeil];
                long j = 0;
                long j2 = 2147483647L;
                int i = 0;
                while (i < iCeil) {
                    long j3 = size - j;
                    if (j3 < 2147483647L) {
                        j2 = j3;
                    }
                    int i2 = i;
                    mappedByteBufferArr[i2] = channel.map(FileChannel.MapMode.READ_ONLY, j, j2);
                    j += j2;
                    i = i2 + 1;
                }
                channel.close();
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                for (int i3 = 0; i3 < iCeil; i3++) {
                    messageDigest.update(mappedByteBufferArr[i3]);
                }
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
                for (byte b : bArrDigest) {
                    char c = cArr[(b & 240) >> 4];
                    char c2 = cArr[b & 15];
                    sb.append(c);
                    sb.append(c2);
                }
                string = sb.toString();
                fileInputStream.close();
                return string;
            } finally {
            }
        } catch (Exception unused) {
            return string;
        }
    }

    public static String d(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = a;
            cArr[i] = cArr2[(b >> 4) & 15];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static String e(String str) {
        try {
            return f(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            f2b.c("MD5Util", "UnsupportedEncodingException " + e.getMessage());
            return null;
        }
    }

    public static String f(byte[] bArr) {
        try {
            return d(MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr));
        } catch (NoSuchAlgorithmException e) {
            f2b.c("MD5Util", "NoSuchAlgorithmException " + e.getMessage());
            return "";
        }
    }

    @NotNull
    public static String g(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            f2b.c("MD5Util", "NoSuchAlgorithmException " + e.getMessage());
            return "";
        } catch (Exception e2) {
            f2b.c("MD5Util", "Exception " + e2.getMessage());
            return "";
        }
    }
}
