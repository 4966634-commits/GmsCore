package com.oplus.aiunit.vision;

import javax.crypto.SecretKey;

/* loaded from: classes4.dex */
public class lm4 extends com.google.security.cryptauth.lib.securegcm.a {
    public final SecretKey b;
    public final SecretKey c;
    public int d;
    public int e;

    public lm4(SecretKey secretKey, SecretKey secretKey2, int i, int i2) {
        super(1);
        this.b = secretKey;
        this.c = secretKey2;
        this.d = i;
        this.e = i2;
    }

    @Override // com.google.security.cryptauth.lib.securegcm.a
    public SecretKey a() {
        return this.c;
    }

    @Override // com.google.security.cryptauth.lib.securegcm.a
    public SecretKey b() {
        return this.b;
    }
}
