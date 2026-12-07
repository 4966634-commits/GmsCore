package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class jkm {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public jkm() {
    }

    public static jkm a(String str, String str2) {
        return b(str, null, str2, null);
    }

    public static jkm b(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        jkm jkmVar = new jkm();
        jkmVar.b = str;
        jkmVar.d = str3;
        jkmVar.e = str2;
        jkmVar.a = str4;
        return jkmVar;
    }

    public static jkm c(String str, String str2) {
        return d(str, null, str2, null);
    }

    public static jkm d(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3)) {
            return null;
        }
        jkm jkmVar = new jkm();
        jkmVar.b = str;
        jkmVar.c = str3;
        jkmVar.e = str2;
        jkmVar.a = str4;
        return jkmVar;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            jkm jkmVar = (jkm) obj;
            if (Objects.equals(this.a, jkmVar.a) && Objects.equals(this.b, jkmVar.b) && Objects.equals(this.c, jkmVar.c) && Objects.equals(this.d, jkmVar.d)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.b;
    }

    public boolean h() {
        if (TextUtils.isEmpty(this.b)) {
            return false;
        }
        return (TextUtils.isEmpty(this.d) && TextUtils.isEmpty(this.c)) ? false : true;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }

    public String toString() {
        return "TargetInfo{name='" + this.a + "', packageName='" + this.b + "', authorities='" + this.c + "', action='" + this.d + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public jkm(jkm jkmVar) {
        this.a = jkmVar.a;
        this.b = jkmVar.b;
        this.c = jkmVar.c;
        this.d = jkmVar.d;
    }
}
