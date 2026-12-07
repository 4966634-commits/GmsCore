package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public class o8h {
    public static byte[] a(byte[] bArr, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
            f2b.o("RsaUtil", "encrypt ALGORITHM_CIPHER=RSA/NONE/OAEPPadding");
            cipher.init(2, key);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            f2b.h("RsaUtil", "[encrypt]====encrypt error! dataLength={" + bArr.length + "}, key=" + key, e);
            return null;
        }
    }

    public static String b(byte[] bArr, String str) {
        return c(bArr, h(str));
    }

    public static String c(byte[] bArr, Key key) {
        byte[] bArrA;
        if (key == null || bArr == null || (bArrA = a(bArr, key)) == null) {
            return null;
        }
        return new String(bArrA);
    }

    public static String d(String str, Key key) {
        byte[] bArrE;
        if (key == null || TextUtils.isEmpty(str) || (bArrE = e(str.getBytes(StandardCharsets.UTF_8), key)) == null) {
            return null;
        }
        return Base64.encodeToString(bArrE, 2);
    }

    public static byte[] e(byte[] bArr, Key key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
            f2b.o("RsaUtil", "encrypt ALGORITHM_CIPHER=RSA/NONE/OAEPPadding");
            cipher.init(1, key);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            f2b.h("RsaUtil", "[encrypt]====encrypt error! dataLength={}, key={}" + bArr.length + "  " + key, e);
            return null;
        }
    }

    public static String f(String str, String str2) {
        return d(str, i(str2));
    }

    public static KeyPair g() throws NoSuchAlgorithmException {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            return keyPairGenerator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            f2b.g("RsaUtil", "generateRSAKeyPair " + e.getMessage());
            return null;
        }
    }

    public static PrivateKey h(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str.getBytes(), 2)));
        } catch (Exception e) {
            f2b.h("RsaUtil", "[getPrivateKey]====getPrivateKey error! base64PrivateKey={}" + str, e);
            return null;
        }
    }

    public static PublicKey i(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.getBytes(), 2)));
        } catch (Exception e) {
            f2b.h("RsaUtil", "[getPublicKey]====getPrivateKey error! base64PrivateKey={}" + str, e);
            return null;
        }
    }

    public static String j(Key key) {
        return key == null ? "" : Base64.encodeToString(key.getEncoded(), 2);
    }
}
