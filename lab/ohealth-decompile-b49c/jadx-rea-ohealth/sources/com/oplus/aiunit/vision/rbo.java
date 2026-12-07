package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.CRC32;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes10.dex */
public class rbo {
    public static long a(RandomAccessFile randomAccessFile) throws IOException {
        try {
            randomAccessFile.seek(0L);
            byte[] bArr = new byte[2048];
            int i = randomAccessFile.read(bArr, 0, 2048);
            CRC32 crc32 = new CRC32();
            while (i > -1) {
                crc32.update(bArr, 0, i);
                i = randomAccessFile.read(bArr, 0, 2048);
            }
            return crc32.getValue();
        } catch (IOException e) {
            f2b.g("VerifyUtil", "fileToCrc32 " + e.getMessage());
            return 0L;
        }
    }

    public static String b(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes(StandardCharsets.UTF_8));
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
            f2b.o("VerifyUtil", "NoSuchAlgorithmException " + e.getMessage());
            return null;
        }
    }
}
