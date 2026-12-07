package com.google.security.cryptauth.lib.securemessage;

import com.google.security.cryptauth.lib.securemessage.SecureMessageProto;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class CryptoOps {
    public static final byte[] a = d("SecureMessage");
    public static final byte[] b = {1};

    public enum EncType {
        NONE(SecureMessageProto.EncScheme.NONE, "InvalidDoNotUseForJCA"),
        AES_256_CBC(SecureMessageProto.EncScheme.AES_256_CBC, "AES/CBC/PKCS5Padding");

        private final SecureMessageProto.EncScheme mEncScheme;
        private final String mJcaName;

        EncType(SecureMessageProto.EncScheme encScheme, String str) {
            this.mEncScheme = encScheme;
            this.mJcaName = str;
        }

        public final SecureMessageProto.EncScheme getEncScheme() {
            return this.mEncScheme;
        }

        public final String getJcaName() {
            return this.mJcaName;
        }

        public static EncType valueOf(SecureMessageProto.EncScheme encScheme) {
            for (EncType encType : values()) {
                if (encType.mEncScheme.equals(encScheme)) {
                    return encType;
                }
            }
            throw new IllegalArgumentException("Unsupported EncType: ".concat(String.valueOf(encScheme)));
        }
    }

    public enum SigType {
        HMAC_SHA256(SecureMessageProto.SigScheme.HMAC_SHA256, "HmacSHA256", false),
        ECDSA_P256_SHA256(SecureMessageProto.SigScheme.ECDSA_P256_SHA256, "SHA256withECDSA", true),
        RSA2048_SHA256(SecureMessageProto.SigScheme.RSA2048_SHA256, "SHA256withRSA", true);

        private final String mJcaName;
        private final boolean mPublicKeyScheme;
        private final SecureMessageProto.SigScheme mSigScheme;

        SigType(SecureMessageProto.SigScheme sigScheme, String str, boolean z) {
            this.mSigScheme = sigScheme;
            this.mJcaName = str;
            this.mPublicKeyScheme = z;
        }

        public final String getJcaName() {
            return this.mJcaName;
        }

        public final SecureMessageProto.SigScheme getSigScheme() {
            return this.mSigScheme;
        }

        public final boolean isPublicKeyScheme() {
            return this.mPublicKeyScheme;
        }

        public static SigType valueOf(SecureMessageProto.SigScheme sigScheme) {
            for (SigType sigType : values()) {
                if (sigType.mSigScheme.equals(sigScheme)) {
                    return sigType;
                }
            }
            throw new IllegalArgumentException("Unsupported SigType: ".concat(String.valueOf(sigScheme)));
        }
    }

    public static byte[] a(SecretKey secretKey, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        if (secretKey == null || bArr == null || bArr2 == null) {
            throw null;
        }
        return b(c(secretKey, bArr), bArr2);
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        try {
            mac.init(new SecretKeySpec(bArr, "AES"));
            mac.update(bArr2);
            return mac.doFinal(b);
        } catch (InvalidKeyException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] c(SecretKey secretKey, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA256");
        try {
            mac.init(new SecretKeySpec(bArr, "AES"));
            byte[] encoded = secretKey.getEncoded();
            if (encoded != null) {
                return mac.doFinal(encoded);
            }
            throw new InvalidKeyException("Cannot get encoded form of SecretKey");
        } catch (InvalidKeyException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] d(String str) {
        try {
            return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(e(str));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("No security provider initialized yet?", e);
        }
    }

    public static byte[] e(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }
}
