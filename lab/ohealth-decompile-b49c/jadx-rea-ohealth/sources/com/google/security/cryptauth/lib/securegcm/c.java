package com.google.security.cryptauth.lib.securegcm;

import com.google.security.cryptauth.lib.securemessage.CryptoOps;
import com.oplus.aiunit.vision.qka;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class c {
    public static final CryptoOps.SigType a = CryptoOps.SigType.HMAC_SHA256;
    public static final CryptoOps.EncType b = CryptoOps.EncType.AES_256_CBC;
    public static final CryptoOps.SigType c = CryptoOps.SigType.ECDSA_P256_SHA256;
    public static final CryptoOps.SigType d = CryptoOps.SigType.RSA2048_SHA256;

    public static SecretKey a(PrivateKey privateKey, PublicKey publicKey) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            KeyAgreement keyAgreement = KeyAgreement.getInstance(qka.a(privateKey) ? "DH" : "ECDH");
            keyAgreement.init(privateKey);
            keyAgreement.doPhase(publicKey, true);
            return qka.b(b(keyAgreement.generateSecret()));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static byte[] b(byte[] bArr) {
        try {
            return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256).digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
