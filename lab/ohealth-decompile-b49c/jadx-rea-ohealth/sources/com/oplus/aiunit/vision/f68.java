package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class f68 {
    public final long a;
    public final long b;
    public final String c;
    public final long d;
    public final long e;
    public final String f;

    public f68(long j, long j2, String str, long j3, long j4, String str2) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = j3;
        this.e = j4;
        this.f = str2;
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.a;
    }

    public String d() {
        return this.f;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.e;
    }

    @NonNull
    public String toString() {
        return "FragmentTimeBean{cutStartTime=" + this.a + ", cutEndTime=" + this.b + ", absolutePath=" + this.c + ", perFilePath=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
