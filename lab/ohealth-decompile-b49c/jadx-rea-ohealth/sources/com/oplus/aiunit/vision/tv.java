package com.oplus.aiunit.vision;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes8.dex */
public class tv {
    public static String a(String str, String str2) throws Exception {
        byte[] bArrDecode = Base64.decode(str2, 0);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrDecode, 0, bArr, 0, 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArr));
        int length = bArrDecode.length - 16;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrDecode, 16, bArr2, 0, length);
        return new String(cipher.doFinal(bArr2), charset);
    }

    public static String b(String str, String str2) throws Exception {
        return Base64.encodeToString(c(str, str2.getBytes(StandardCharsets.UTF_8)), 2);
    }

    public static byte[] c(String str, byte[] bArr) throws Exception {
        byte[] bArrD = d(16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArrD));
        byte[] bArrDoFinal = cipher.doFinal(bArr);
        byte[] bArr2 = new byte[bArrDoFinal.length + 16];
        System.arraycopy(bArrD, 0, bArr2, 0, 16);
        System.arraycopy(bArrDoFinal, 0, bArr2, 16, bArrDoFinal.length);
        return bArr2;
    }

    public static byte[] d(int i) {
        byte[] bArr = new byte[i];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
