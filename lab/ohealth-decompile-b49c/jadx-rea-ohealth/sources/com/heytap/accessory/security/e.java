package com.heytap.accessory.security;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.heytap.accessory.pair.utils.SecurityUtils;
import com.heytap.accessory.utils.ByteUtils;
import com.heytap.accessory.utils.HexUtils;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes8.dex */
public class e {
    @Nullable
    public static Pair<String, Cipher> a() {
        return c(SecurityUtils.AES_CBC_NOPADDING);
    }

    public static Cipher b(String str) {
        return a(str, SecurityUtils.AES_CBC_NOPADDING);
    }

    @Nullable
    public static Pair<String, Cipher> c(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher;
        SecretKey secretKeyA;
        com.heytap.accessory.base.logging.a.a("CipherUtils - kscTrack", "getEncryptCipher algorithm: " + str);
        try {
            cipher = Cipher.getInstance(str);
        } catch (Exception unused) {
            cipher = null;
        }
        try {
            secretKeyA = a(str);
        } catch (Exception unused2) {
            secretKeyA = null;
            if (cipher != null) {
            }
            com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack - kscTrack", "getEncryptCipher, cipher is null or secretKey is null. return. algorithm: " + str);
            return null;
        }
        if (cipher != null || secretKeyA == null) {
            com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack - kscTrack", "getEncryptCipher, cipher is null or secretKey is null. return. algorithm: " + str);
            return null;
        }
        try {
            cipher.init(1, secretKeyA);
            String strByteArrayToHexStr = HexUtils.byteArrayToHexStr(((IvParameterSpec) cipher.getParameters().getParameterSpec(IvParameterSpec.class)).getIV());
            com.heytap.accessory.base.logging.a.a("CipherUtils - kscTrack - kscTrack", "getEncryptCipher, iv is " + strByteArrayToHexStr);
            return new Pair<>(strByteArrayToHexStr, cipher);
        } catch (Exception unused3) {
            return null;
        }
    }

    public static Cipher a(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher;
        SecretKey secretKeyA;
        if (TextUtils.isEmpty(str)) {
            com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack", "iv can't be empty. return.");
            return null;
        }
        try {
            cipher = Cipher.getInstance(str2);
            try {
                secretKeyA = a(str2);
            } catch (Exception unused) {
                secretKeyA = null;
                if (cipher == null) {
                }
                com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack - kscTrack", "getEncryptCipher, cipher is null or secretKey is null. return. algorithm: " + str2);
                return null;
            }
        } catch (Exception unused2) {
            cipher = null;
        }
        if (cipher == null && secretKeyA != null) {
            try {
                cipher.init(2, secretKeyA, b.a(HexUtils.hexStrToByteArray(str)));
                return cipher;
            } catch (Exception unused3) {
                return null;
            }
        }
        com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack - kscTrack", "getEncryptCipher, cipher is null or secretKey is null. return. algorithm: " + str2);
        return null;
    }

    public static byte[] b(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(h.a().b("hmac_sha_256_key_alias"));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            com.heytap.accessory.base.logging.a.a("CipherUtils - kscTrack", "hmac sha256 failed.", e);
            return null;
        }
    }

    public static SecretKey a(String str) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        String str2 = SecurityUtils.AES_CBC_NOPADDING.equals(str) ? "ksc_key_alias" : null;
        if ("AES/CTR/NoPadding".equals(str)) {
            str2 = "aes_ctr_key_alias";
        }
        return h.a().a(str2);
    }

    public static Pair<String, byte[]> a(byte[] bArr) {
        Object obj;
        if (ByteUtils.isEmpty(bArr)) {
            return null;
        }
        try {
            Pair<String, Cipher> pairC = c("AES/CTR/NoPadding");
            if (pairC != null && (obj = pairC.second) != null) {
                return new Pair<>((String) pairC.first, ((Cipher) obj).doFinal(bArr));
            }
            com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack", "init cipher failed in encrypt");
            return null;
        } catch (Exception e) {
            com.heytap.accessory.base.logging.a.a("CipherUtils - kscTrack", "encrypt failed.", e);
            return null;
        }
    }

    public static byte[] a(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && !ByteUtils.isEmpty(bArr)) {
            try {
                Cipher cipherA = a(str, "AES/CTR/NoPadding");
                if (cipherA == null) {
                    com.heytap.accessory.base.logging.a.b("CipherUtils - kscTrack", "init cipher failed in decrypt");
                    return null;
                }
                return cipherA.doFinal(bArr);
            } catch (Exception e) {
                com.heytap.accessory.base.logging.a.a("CipherUtils - kscTrack", "decrypt failed.", e);
            }
        }
        return null;
    }
}
