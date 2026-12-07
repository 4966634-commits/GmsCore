package com.heytap.mspsdk.util.md5;

import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes9.dex */
public class a {
    public static MessageDigest a(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    public static String b(byte[] bArr) {
        return String.format("%032x", new BigInteger(1, bArr));
    }

    public static String c(String str) throws IOException {
        MessageDigest messageDigestA = a(MessageDigestAlgorithms.MD5);
        messageDigestA.update(str.getBytes());
        return b(messageDigestA.digest());
    }
}
