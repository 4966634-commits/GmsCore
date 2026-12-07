package com.oplus.aiunit.vision;

import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class d4 extends p2 {
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public List l;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        int i;
        int i2;
        int iC;
        int iC2;
        int iC3;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 1, bArr2, 0, 4);
            int iC4 = o3q.C(bArr2);
            int i3 = iC4 & 3;
            int i4 = (iC4 >> 2) & 3;
            int i5 = (iC4 >> 4) & 3;
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 5, bArr3, 0, 4);
            int iC5 = o3q.C(bArr3);
            byte[] bArr4 = new byte[2];
            System.arraycopy(bArr, 9, bArr4, 0, 2);
            int iD = o3q.D(bArr4);
            byte[] bArr5 = new byte[2];
            System.arraycopy(bArr, 11, bArr5, 0, 2);
            int iD2 = o3q.D(bArr5);
            byte[] bArr6 = new byte[2];
            System.arraycopy(bArr, 13, bArr6, 0, 2);
            int iD3 = o3q.D(bArr6);
            if (i3 != 0 || i4 != 0 || i5 != 0) {
                int i6 = 15;
                for (int i7 = 0; i7 < iD3; i7++) {
                    if (i3 > 0) {
                        byte[] bArr7 = new byte[4];
                        int i8 = 4 - i3;
                        System.arraycopy(bArr, i6, bArr7, i8, i3);
                        int iC6 = o3q.C(bArr7);
                        int i9 = i6 + i3;
                        byte[] bArr8 = new byte[4];
                        System.arraycopy(bArr, i9, bArr8, i8, i3);
                        int iC7 = o3q.C(bArr8);
                        int i10 = i9 + i3;
                        byte[] bArr9 = new byte[4];
                        System.arraycopy(bArr, i10, bArr9, i8, i3);
                        i6 = i10 + i3;
                        iC = o3q.C(bArr9);
                        i = iC6;
                        i2 = iC7;
                    } else {
                        i = 0;
                        i2 = 0;
                        iC = 0;
                    }
                    if (i4 > 0) {
                        byte[] bArr10 = new byte[4];
                        System.arraycopy(bArr, i6, bArr10, 4 - i4, i4);
                        i6 += i4;
                        iC2 = o3q.C(bArr10);
                    } else {
                        iC2 = 0;
                    }
                    if (i5 > 0) {
                        byte[] bArr11 = new byte[4];
                        System.arraycopy(bArr, i6, bArr11, 4 - i5, i5);
                        i6++;
                        iC3 = o3q.C(bArr11);
                    } else {
                        iC3 = 0;
                    }
                    l(new e4(i, i2, iC, iC2, iC3));
                }
            }
            s(i3);
            n(i4);
            q(i5);
            r(iC5);
            o(iD);
            p(iD2);
            m(iD3);
        } catch (Exception unused) {
        }
    }

    public void l(e4 e4Var) {
        this.l.add(e4Var);
    }

    public void m(int i) {
        this.k = i;
    }

    public void n(int i) {
        this.f = i;
    }

    public void o(int i) {
        this.i = i;
    }

    public void p(int i) {
        this.j = i;
    }

    public void q(int i) {
        this.g = i;
    }

    public void r(int i) {
        this.h = i;
    }

    public void s(int i) {
        this.e = i;
    }

    public String toString() {
        return "ATSensorData{gSensorSize=" + this.e + ", heartRateSize=" + this.f + ", stepSize=" + this.g + ", utc=" + this.h + ", offset=" + this.i + ", remainCount=" + this.j + ", sensorItems=" + this.l + AbstractJsonLexerKt.END_OBJ;
    }
}
