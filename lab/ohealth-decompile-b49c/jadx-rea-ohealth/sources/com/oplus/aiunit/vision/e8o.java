package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class e8o {
    public final String a;
    public final String b;
    public final String c;
    public boolean d;
    public boolean e;

    public e8o(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.d;
    }

    public void f(boolean z) {
        this.e = z;
    }

    public void g(boolean z) {
        this.d = z;
    }

    @NonNull
    public String toString() {
        return "UserSetRegionItem{mCountryCode='" + this.b + "', mCountryName='" + this.a + "', mPhoneCode='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
