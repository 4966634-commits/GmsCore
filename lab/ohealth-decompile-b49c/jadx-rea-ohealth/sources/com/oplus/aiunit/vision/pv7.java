package com.oplus.aiunit.vision;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;

/* loaded from: classes9.dex */
public class pv7 extends PushbackReader {
    public int i;
    public int j;
    public int k;

    public pv7(Reader reader) {
        super(reader, 8);
        this.i = 0;
        this.j = 0;
        this.k = 0;
    }

    public final char h(char c) {
        int i = this.i;
        if (i != 0) {
            if (i == 1) {
                if (c == '#') {
                    this.i = 2;
                    return c;
                }
                this.i = 5;
                return c;
            }
            if (i == 2) {
                if (c == 'x') {
                    this.j = 0;
                    this.k = 0;
                    this.i = 3;
                    return c;
                }
                if ('0' > c || c > '9') {
                    this.i = 5;
                    return c;
                }
                this.j = Character.digit(c, 10);
                this.k = 1;
                this.i = 4;
                return c;
            }
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        this.i = 0;
                        return c;
                    }
                } else {
                    if ('0' <= c && c <= '9') {
                        this.j = (this.j * 10) + Character.digit(c, 10);
                        int i2 = this.k + 1;
                        this.k = i2;
                        if (i2 <= 5) {
                            this.i = 4;
                            return c;
                        }
                        this.i = 5;
                        return c;
                    }
                    if (c != ';' || !gao.c((char) this.j)) {
                        this.i = 5;
                        return c;
                    }
                }
            } else {
                if (('0' <= c && c <= '9') || (('a' <= c && c <= 'f') || ('A' <= c && c <= 'F'))) {
                    this.j = (this.j * 16) + Character.digit(c, 16);
                    int i3 = this.k + 1;
                    this.k = i3;
                    if (i3 <= 4) {
                        this.i = 3;
                        return c;
                    }
                    this.i = 5;
                    return c;
                }
                if (c != ';' || !gao.c((char) this.j)) {
                    this.i = 5;
                    return c;
                }
            }
            this.i = 0;
            return (char) this.j;
        }
        if (c == '&') {
            this.i = 1;
        }
        return c;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        boolean z;
        char[] cArr2 = new char[8];
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            z = true;
            while (z && i3 < i2) {
                z = super.read(cArr2, i4, 1) == 1;
                if (z) {
                    char cH = h(cArr2[i4]);
                    int i5 = this.i;
                    if (i5 == 0) {
                        if (gao.c(cH)) {
                            cH = ' ';
                        }
                        cArr[i] = cH;
                        i3++;
                        i++;
                    } else {
                        i4++;
                        if (i5 == 5) {
                            unread(cArr2, 0, i4);
                        }
                    }
                    i4 = 0;
                } else if (i4 > 0) {
                    break;
                }
            }
            unread(cArr2, 0, i4);
            this.i = 5;
            i4 = 0;
        }
        if (i3 > 0 || z) {
            return i3;
        }
        return -1;
    }
}
