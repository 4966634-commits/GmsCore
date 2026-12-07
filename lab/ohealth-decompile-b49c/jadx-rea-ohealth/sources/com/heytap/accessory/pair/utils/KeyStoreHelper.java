package com.heytap.accessory.pair.utils;

import android.security.keystore.KeyProtection;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.accessory.pair.logging.PairLog;
import com.heytap.accessory.pair.logging.SensitiveLogUtils;
import com.oplus.aiunit.vision.r6p;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* loaded from: classes8.dex */
public class KeyStoreHelper {
    private static final String KEY_FORMAT_RAW = "RAW";
    private static final String KEY_STORE_TYPE = "AndroidKeyStore";
    private static final String TAG = "KeyStoreHelper";
    private static volatile KeyStoreHelper sInstance;
    private static KeyStore sKeyStore;

    public static class MasterSecretKey implements SecretKey {
        String mAlgorithm;
        byte[] mToEncode;

        public MasterSecretKey(byte[] bArr, String str) {
            this.mToEncode = bArr;
            this.mAlgorithm = str;
        }

        @Override // java.security.Key
        public String getAlgorithm() {
            return this.mAlgorithm;
        }

        @Override // java.security.Key
        public byte[] getEncoded() {
            return this.mToEncode;
        }

        @Override // java.security.Key
        public String getFormat() {
            return KeyStoreHelper.KEY_FORMAT_RAW;
        }
    }

    private KeyStoreHelper() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(KEY_STORE_TYPE);
        sKeyStore = keyStore;
        keyStore.load(null);
    }

    public static KeyStoreHelper getInstance() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (sInstance == null) {
            synchronized (KeyStoreHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new KeyStoreHelper();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public SecretKey getAESKeyForce(String str) {
        SecretKey key;
        SecretKey key2 = getKey(str);
        if (key2 != null) {
            return key2;
        }
        synchronized (KeyStoreHelper.class) {
            key = getKey(str);
            if (key == null) {
                try {
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
                    keyGenerator.init(256);
                    key = keyGenerator.generateKey();
                    PairLog.i(TAG, "generateKey alias: " + str + ", secret: " + SensitiveLogUtils.toMd5IfNeed(key.getEncoded(), 4));
                    sKeyStore.setEntry(str, new KeyStore.SecretKeyEntry(key), new KeyProtection.Builder(3).setBlockModes("CBC").setEncryptionPaddings("NoPadding").build());
                } catch (Exception e) {
                    r6p.b(TAG, "getAESKeyForce: ex " + e);
                }
            }
        }
        return key;
    }

    @Nullable
    public SecretKey getKey(String str) {
        try {
            return (SecretKey) sKeyStore.getKey(str, null);
        } catch (Exception e) {
            r6p.b(TAG, "getKey: ex " + e);
            return null;
        }
    }

    public Mac getMac() throws SecurityException {
        try {
            return Mac.getInstance("HmacSHA512");
        } catch (Exception e) {
            throw new SecurityException(e);
        }
    }

    public byte[] hmac(@NonNull SecretKey secretKey, byte[] bArr, int i) throws SecurityException, InvalidKeyException {
        Mac mac = getMac();
        try {
            mac.init(secretKey);
            return hmac(mac, bArr, i);
        } catch (InvalidKeyException e) {
            throw new SecurityException(e);
        }
    }

    public void setAESEntry(String str, byte[] bArr) throws KeyStoreException {
        sKeyStore.setEntry(str, new KeyStore.SecretKeyEntry(new MasterSecretKey(bArr, SecurityUtils.AES_CBC_NOPADDING)), new KeyProtection.Builder(2).build());
    }

    public void setHmacEntry(String str, byte[] bArr) throws KeyStoreException {
        sKeyStore.setEntry(str, new KeyStore.SecretKeyEntry(new MasterSecretKey(bArr, "HmacSHA512")), new KeyProtection.Builder(4).build());
    }

    public byte[] hmac(Mac mac, byte[] bArr, int i) throws IllegalStateException {
        byte[] bArrDoFinal = mac.doFinal(bArr);
        byte[] bArr2 = new byte[i];
        SystemUtils.arraycopy(bArrDoFinal, 0, bArr2, 0, i);
        return bArr2;
    }
}
