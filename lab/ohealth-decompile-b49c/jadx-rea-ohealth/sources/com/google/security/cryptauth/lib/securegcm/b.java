package com.google.security.cryptauth.lib.securegcm;

import com.google.security.cryptauth.lib.securemessage.CryptoOps;
import com.oplus.aiunit.vision.qka;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.SecretKey;

/* loaded from: classes4.dex */
public class b {
    public static final byte[] a = {-126, -86, 85, -96, -45, -105, -8, -125, 70, -54, 28, -18, -115, 57, 9, -71, 95, 19, -6, 125, -21, 29, 74, -77, -125, 118, -72, 37, 109, -88, 85, 16};

    public static SecretKey a(SecretKey secretKey, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        return qka.b(CryptoOps.a(secretKey, a, str.getBytes()));
    }
}
