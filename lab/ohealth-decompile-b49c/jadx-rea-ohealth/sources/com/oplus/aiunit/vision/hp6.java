package com.oplus.aiunit.vision;

import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes9.dex */
public final class hp6 {
    public StringBuilder a;
    public StringBuilder b;
    public Charset c;

    public hp6() {
        this.c = StandardCharsets.ISO_8859_1;
        this.a = new StringBuilder();
    }

    public void a(byte b) {
        this.a.append((char) (b & 255));
    }

    public void b(char c) {
        this.a.append((char) (c & 255));
    }

    public void c(int i) {
        d(String.valueOf(i));
    }

    public void d(String str) {
        this.a.append(str);
    }

    public void e(StringBuilder sb) {
        g();
        this.b.append((CharSequence) sb);
    }

    public void f(int i) throws FormatException {
        g();
        CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i);
        if (characterSetECIByValue == null) {
            throw FormatException.getFormatInstance();
        }
        this.c = characterSetECIByValue.getCharset();
    }

    public final void g() {
        Charset charset = this.c;
        Charset charset2 = StandardCharsets.ISO_8859_1;
        if (charset.equals(charset2)) {
            if (this.a.length() > 0) {
                StringBuilder sb = this.b;
                if (sb == null) {
                    this.b = this.a;
                    this.a = new StringBuilder();
                    return;
                } else {
                    sb.append((CharSequence) this.a);
                    this.a = new StringBuilder();
                    return;
                }
            }
            return;
        }
        if (this.a.length() > 0) {
            byte[] bytes = this.a.toString().getBytes(charset2);
            this.a = new StringBuilder();
            StringBuilder sb2 = this.b;
            if (sb2 == null) {
                this.b = new StringBuilder(new String(bytes, this.c));
            } else {
                sb2.append(new String(bytes, this.c));
            }
        }
    }

    public boolean h() {
        if (this.a.length() != 0) {
            return false;
        }
        StringBuilder sb = this.b;
        return sb == null || sb.length() == 0;
    }

    public int i() {
        return toString().length();
    }

    public String toString() {
        g();
        StringBuilder sb = this.b;
        return sb == null ? "" : sb.toString();
    }

    public hp6(int i) {
        this.c = StandardCharsets.ISO_8859_1;
        this.a = new StringBuilder(i);
    }
}
