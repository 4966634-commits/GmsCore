package com.heytap.accessory.security;

import android.security.keystore.KeyProtection;
import androidx.annotation.Nullable;
import com.heytap.accessory.logging.SensitiveLogUtils;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/* loaded from: classes8.dex */
public class h {
    public static final String a = "h";
    public static volatile h b;
    public static KeyStore c;

    public static class a implements SecretKey {
        public byte[] a;
        public String b;

        public a(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }

        @Override // java.security.Key
        public String getAlgorithm() {
            return this.b;
        }

        @Override // java.security.Key
        public byte[] getEncoded() {
            return this.a;
        }

        @Override // java.security.Key
        public String getFormat() {
            return "RAW";
        }
    }

    public h() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        c = keyStore;
        keyStore.load(null);
    }

    public static h a() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (b == null) {
            synchronized (h.class) {
                try {
                    if (b == null) {
                        b = new h();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public SecretKey b(String str) {
        SecretKey secretKeyC;
        SecretKey secretKeyC2 = c(str);
        if (secretKeyC2 != null) {
            return secretKeyC2;
        }
        synchronized (h.class) {
            secretKeyC = c(str);
            if (secretKeyC == null) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
                    keyGenerator.init(256);
                    secretKeyC = keyGenerator.generateKey();
                    com.heytap.accessory.base.logging.a.c(a, "getHmacKeyForce alias: " + str + ", secret: " + SensitiveLogUtils.toMd5IfNeed(secretKeyC.getEncoded(), 4));
                    c.setEntry(str, new KeyStore.SecretKeyEntry(secretKeyC), new KeyProtection.Builder(4).build());
                } catch (Exception unused) {
                }
            }
        }
        return secretKeyC;
    }

    @Nullable
    public SecretKey c(String str) {
        try {
            return (SecretKey) c.getKey(str, null);
        } catch (Exception e) {
            com.heytap.accessory.base.logging.a.b(a, "getKey error," + e);
            return null;
        }
    }

    public SecretKey a(String str) {
        String str2;
        if ("ksc_key_alias".equals(str)) {
            str2 = "CBC";
        } else {
            str2 = "";
        }
        if ("aes_ctr_key_alias".equals(str)) {
            str2 = "CTR";
        }
        return a(str, str2);
    }

    public SecretKey a(String str, String str2) {
        SecretKey secretKeyC;
        SecretKey secretKeyC2 = c(str);
        if (secretKeyC2 != null) {
            return secretKeyC2;
        }
        synchronized (h.class) {
            secretKeyC = c(str);
            if (secretKeyC == null) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(256);
                    secretKeyC = keyGenerator.generateKey();
                    com.heytap.accessory.base.logging.a.c(a, "generateKey alias: " + str + ", secret: " + SensitiveLogUtils.toMd5IfNeed(secretKeyC.getEncoded(), 4));
                    c.setEntry(str, new KeyStore.SecretKeyEntry(secretKeyC), new KeyProtection.Builder(3).setBlockModes(str2).setEncryptionPaddings("NoPadding").build());
                } catch (Exception e) {
                    com.heytap.accessory.base.logging.a.e(a, "getAESKeyForce error," + e);
                }
            }
        }
        return secretKeyC;
    }
}
