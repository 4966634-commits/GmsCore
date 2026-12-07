package com.oplus.aiunit.vision;

import java.security.PrivateKey;
import java.security.interfaces.ECPrivateKey;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public class qka {
    public static boolean a(PrivateKey privateKey) {
        return !(privateKey instanceof ECPrivateKey);
    }

    public static SecretKey b(byte[] bArr) {
        return new SecretKeySpec(bArr, "AES");
    }
}
