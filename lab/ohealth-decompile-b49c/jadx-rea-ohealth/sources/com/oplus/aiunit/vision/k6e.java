package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class k6e {
    public String a;
    public String b;
    public boolean c;
    public int d;

    public k6e() {
        this.d = 1;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public boolean d() {
        return this.c;
    }

    public void e(String str) {
        this.b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.b, ((k6e) obj).b);
    }

    public void f(String str) {
        this.a = str;
    }

    public void g(boolean z) {
        this.c = z;
    }

    public int hashCode() {
        return Objects.hash(this.b);
    }

    public String toString() {
        return "PairDeviceInfo{deviceName='" + this.a + "', deviceMac='" + d7b.a(this.b) + "', isTransfer='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public k6e(int i) {
        this.d = i;
    }
}
