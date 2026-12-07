package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class l3 extends p2 {
    public int e;
    public long f;
    public int g;
    public int h;
    public int i;
    public List j;
    public boolean k;

    public l3(byte[] bArr) {
        super(bArr);
        this.e = 0;
        this.k = false;
    }

    public static l3 m(byte[] bArr, String str) {
        if (bArr != null && bArr.length >= 0) {
            int iD = 0;
            try {
                if ((bArr[0] & 1) == 0) {
                    if (bArr.length >= 2) {
                        iD = bArr[1] & 255;
                    }
                } else if (bArr.length >= 4) {
                    byte[] bArr2 = new byte[2];
                    System.arraycopy(bArr, 2, bArr2, 0, 2);
                    iD = o3q.D(bArr2);
                }
                l3 l3Var = new l3(null);
                l3Var.p(System.currentTimeMillis() / 1000);
                l3Var.i(o2.a.format(new Date(l3Var.l() * 1000)));
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(iD));
                l3Var.n(arrayList);
                l3Var.h(str);
                l3Var.o(true);
                return l3Var;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        int i;
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            int iJ = j(byteBufferOrder.get());
            this.a = iJ;
            if (iJ == 16) {
                this.e = j(byteBufferOrder.get());
                i = 5;
            } else {
                i = 60;
            }
            long j = byteBufferOrder.getInt();
            this.f = j;
            this.c = e(j);
            this.g = j(byteBufferOrder.get()) * i;
            this.h = k(byteBufferOrder.getShort());
            this.i = k(byteBufferOrder.getShort());
            int iPosition = byteBufferOrder.position();
            byte[] bArr3 = this.b;
            int length = bArr3.length - iPosition;
            byte[] bArr4 = new byte[length];
            System.arraycopy(bArr3, iPosition, bArr4, 0, length);
            this.j = new ArrayList();
            for (int i2 = 0; i2 < this.i; i2++) {
                this.j.add(i2, Integer.valueOf(j(bArr4[i2])));
            }
            this.k = false;
        } catch (Exception unused) {
        }
    }

    public long l() {
        return this.f;
    }

    public void n(List list) {
        this.j = list;
    }

    public void o(boolean z) {
        this.k = z;
    }

    public void p(long j) {
        this.f = j;
    }

    public String toString() {
        return "ATHeartRateData{, type=" + this.e + ", utc=" + this.f + ", offset=" + this.g + ", remainCount=" + this.h + ", dataSize=" + this.i + ", heartRates=" + g(this.j) + ", isRealtimeData=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }
}
