package com.google.security.cryptauth.lib.securegcm;

import androidx.annotation.VisibleForTesting;
import javax.crypto.SecretKey;

/* loaded from: classes4.dex */
public abstract class a {
    public final int a;

    public a(int i) {
        this.a = i;
    }

    @VisibleForTesting
    public abstract SecretKey a();

    @VisibleForTesting
    public abstract SecretKey b();
}
