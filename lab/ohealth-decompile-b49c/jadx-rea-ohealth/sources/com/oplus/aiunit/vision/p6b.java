package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public class p6b {
    public static String a(String str) {
        String strB = b(str);
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        return strB.substring(0, 8);
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            f2b.v("MD5Util", "[strToMD5] string is null and return. ");
            return null;
        }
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
        } catch (UnsupportedEncodingException e) {
            f2b.c("MD5Util", "UnsupportedEncodingException " + e.getMessage());
            return null;
        } catch (NoSuchAlgorithmException e2) {
            f2b.c("MD5Util", "NoSuchAlgorithmException " + e2.getMessage());
            return null;
        }
    }
}
