package com.oplus.aiunit.vision;

import com.google.common.base.VerifyException;

/* loaded from: classes4.dex */
public final class obo {
    public static void a(boolean z, String str, Object obj) {
        if (!z) {
            throw new VerifyException(cql.c(str, obj));
        }
    }
}
