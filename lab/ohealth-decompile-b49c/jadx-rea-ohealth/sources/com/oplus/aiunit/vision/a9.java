package com.oplus.aiunit.vision;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public class a9 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b = d(256);
    public static final byte[] c = c("AES/CTR/NoPadding");

    public static String a(String str, String str2, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            byte[] bArrDecode = Base64.decode(str2, 2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr2));
            return new String(cipher.doFinal(bArrDecode), a);
        } catch (Exception e) {
            vb.a("AcIntercept.Aes", "decrypt base64Data:" + str2);
            vb.a("AcIntercept.Aes", "decrypt Exception:" + e.getMessage());
            return "";
        }
    }

    public static String b(String str, String str2, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            return Base64.encodeToString(cipher.doFinal(str2.getBytes(a)), 2);
        } catch (Exception e) {
            vb.a("AcIntercept.Aes", "decrypt encrypt:" + e.getMessage());
            return null;
        }
    }

    public static byte[] c(String str) {
        try {
            byte[] bArr = new byte[Cipher.getInstance(str).getBlockSize()];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException e) {
            vb.a("AcIntercept.Aes", "generateAesIv Exception:" + e.getMessage());
            throw new RuntimeException(e);
        } catch (NoSuchPaddingException e2) {
            vb.a("AcIntercept.Aes", "generateAesIv Exception:" + e2.getMessage());
            throw new RuntimeException(e2);
        }
    }

    public static byte[] d(int i) throws NoSuchAlgorithmException {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(i);
            return keyGenerator.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            vb.a("AcIntercept.Aes", "generateAesSecretKey Exception:" + e.getMessage());
            return null;
        }
    }
}
