package com.oplus.aiunit.vision;

import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes9.dex */
public class p38 {
    public final String a;
    public final String b;
    public final String c;
    public final float d;

    @Nullable
    public Typeface e;

    public p38(String str, String str2, String str3, float f) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = f;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    @Nullable
    public Typeface d() {
        return this.e;
    }

    public void e(@Nullable Typeface typeface) {
        this.e = typeface;
    }
}
