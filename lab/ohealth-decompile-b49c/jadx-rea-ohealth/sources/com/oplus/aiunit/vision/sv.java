package com.oplus.aiunit.vision;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes7.dex */
public class sv {
    public static String a(String str) throws Exception {
        String strF = l31.b().f(c(256));
        return b(str, strF) + "%AESK1%" + strF;
    }

    public static String b(String str, String str2) throws Exception {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(l31.a().a(str2), "AES");
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(1, secretKeySpec);
            String strF = l31.b().f(cipher.getIV());
            return l31.b().f(cipher.doFinal(str.getBytes())) + "%IV1%" + strF;
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    public static byte[] c(int i) throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(i);
        return keyGenerator.generateKey().getEncoded();
    }
}
