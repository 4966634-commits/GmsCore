package com.oplus.aiunit.vision;

import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes2.dex */
public class aql {
    public static String a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            } catch (Exception unused) {
            }
        }
        return "";
    }
}
