package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class g4 extends p2 {
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public List s;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = byteBufferOrder.getInt();
            this.f = byteBufferOrder.getInt();
            this.g = byteBufferOrder.getInt();
            this.h = byteBufferOrder.getInt();
            this.i = byteBufferOrder.getInt();
            this.j = byteBufferOrder.getInt();
            this.k = byteBufferOrder.getInt();
            this.l = j(byteBufferOrder.get());
            this.m = j(byteBufferOrder.get());
            this.n = j(byteBufferOrder.get());
            this.o = j(byteBufferOrder.get());
            this.p = j(byteBufferOrder.get());
            this.q = j(byteBufferOrder.get());
            this.r = j(byteBufferOrder.get());
            this.s = new ArrayList();
            do {
                long j = byteBufferOrder.getInt();
                long j2 = byteBufferOrder.getInt();
                int iJ = j(byteBufferOrder.get());
                int i = byteBufferOrder.getInt();
                h4 h4Var = new h4(iJ);
                h4Var.c(j);
                h4Var.b(j2);
                h4Var.a(i);
                this.s.add(h4Var);
            } while (this.b.length - byteBufferOrder.position() >= 13);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATSleepReportData{bedTime=" + this.e + ", getupTime=" + this.f + ", awakeTime=" + this.g + ", awakeCount=" + this.h + ", remDuration=" + this.i + ", lightSleepDuration=" + this.j + ", deepSleepDuration=" + this.k + ", sleepType=" + this.l + ", remainCount=" + this.m + ", dataOffset=" + this.n + ", reserved=" + this.o + ", totalNumberOfSleepItem=" + this.p + ", offsetOfSleepItem=" + this.q + ", countOfSleepItem=" + this.r + ", reportItems=" + this.s + AbstractJsonLexerKt.END_OBJ;
    }
}
