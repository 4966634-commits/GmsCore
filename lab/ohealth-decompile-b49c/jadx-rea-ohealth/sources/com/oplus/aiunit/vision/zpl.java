package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes8.dex */
public class zpl {
    public static final Charset a;
    public static final int b;

    static {
        Charset charset = StandardCharsets.UTF_8;
        a = charset;
        b = "…".getBytes(charset).length;
    }

    public static String a(String str, int i) {
        return b(str, i, true);
    }

    public static String b(String str, int i, boolean z) {
        boolean z2;
        f2b.c("StringUtils", "limitBytes, src: " + str + ", limit: " + i);
        if (TextUtils.isEmpty(str) || i <= 0) {
            return "";
        }
        f2b.c("StringUtils", "limitBytes, step1 fixStr: " + str);
        if (str.codePointCount(0, str.length()) > i) {
            str = str.substring(0, str.offsetByCodePoints(0, i));
            f2b.c("StringUtils", "limitBytes, step2 fixStr: " + str);
            z2 = true;
        } else {
            z2 = false;
        }
        byte[] bytes = str.getBytes(a);
        boolean z3 = bytes.length <= i ? z2 : true;
        if (z3 && z) {
            i -= b;
        }
        f2b.c("StringUtils", "limitBytes, fixLimit: " + i);
        int iCodePointCount = str.codePointCount(0, str.length());
        while (bytes.length > i) {
            str = str.substring(0, str.offsetByCodePoints(0, iCodePointCount));
            bytes = str.getBytes(a);
            iCodePointCount--;
        }
        if (z3 && z) {
            str = str + "…";
        }
        f2b.c("StringUtils", "limitBytes, fixed str: " + str + ", fixed bytes: " + Arrays.toString(bytes));
        return str;
    }

    public static String c(String str, int i) {
        return b(str, i, false);
    }

    public static String d(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b2 : bArrDigest) {
                int i = b2 & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            f2b.c("StringUtils", "UnsupportedEncodingException " + e.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e2) {
            f2b.c("StringUtils", "NoSuchAlgorithmException " + e2.getMessage());
            return null;
        }
    }
}
