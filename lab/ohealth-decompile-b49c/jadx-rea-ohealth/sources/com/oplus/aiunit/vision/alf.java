package com.oplus.aiunit.vision;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* loaded from: classes8.dex */
public class alf {
    public static final SecureRandom a;

    static {
        try {
            a = SecureRandom.getInstance("SHA1PRNG");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public static int a(int i) {
        try {
            return a.nextInt(i);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
