package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.fqh;

/* loaded from: classes8.dex */
public final class oz8 extends fqh {
    public final String i;
    public final fqh j;

    public oz8(String str, fqh fqhVar) {
        this.i = str;
        this.j = fqhVar;
    }

    public static fqh a(fqh fqhVar, String str) {
        return b(fqhVar, str, null);
    }

    public static fqh b(fqh fqhVar, String str, @Nullable String str2) {
        return fqhVar instanceof oz8 ? fqhVar : new oz8(lmm.c(str, str2), fqhVar);
    }

    @Override // com.oplus.aiunit.vision.fqh
    @NonNull
    public fqh.c createWorker() {
        return new o09(this.i, this.j.createWorker());
    }
}
