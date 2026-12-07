package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class q2 extends p2 {
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public boolean k;
    public boolean l;
    public String m;
    public String n;
    public int o;
    public String p;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            byte[] bArr2 = new byte[6];
            byteBufferOrder.get(bArr2, 0, 6);
            this.e = o3q.y(bArr2);
            byte[] bArr3 = new byte[5];
            byteBufferOrder.get(bArr3, 0, 5);
            this.f = o3q.r(bArr3);
            byte[] bArr4 = new byte[4];
            byteBufferOrder.get(bArr4, 0, 4);
            this.g = o3q.h(bArr4);
            byte[] bArr5 = new byte[4];
            byteBufferOrder.get(bArr5, 0, 4);
            this.h = o3q.h(bArr5);
            this.i = j(byteBufferOrder.get());
            int iJ = j(byteBufferOrder.get());
            this.j = iJ;
            this.k = iJ == 1;
            this.l = iJ == 3;
            if (iJ == 0) {
                this.m = j(byteBufferOrder.get()) + ":" + j(byteBufferOrder.get());
                this.n = j(byteBufferOrder.get()) + ":" + j(byteBufferOrder.get());
            }
            if (bArr.length - byteBufferOrder.position() >= 4) {
                this.o = byteBufferOrder.getInt();
            }
            if (bArr.length - byteBufferOrder.position() > 0) {
                int length = (bArr.length - byteBufferOrder.position()) - 1;
                byte[] bArr6 = new byte[length];
                byteBufferOrder.get(bArr6, 0, length);
                this.p = o3q.F(bArr6);
            }
        } catch (Exception unused) {
        }
    }

    public String l() {
        return this.f;
    }

    public String toString() {
        return "ATDeviceInfo{deviceMac='" + this.e + "', model='" + this.f + "', firmwareVersion='" + this.g + "', hardwareVersion='" + this.h + "', timezone=" + this.i + ", flag=" + this.j + ", statusOfHeartRate=" + this.k + ", stateOfBond=" + this.l + ", startTimeOfHRDisable='" + this.m + "', endTimeOfHRDisable='" + this.n + "', remainDataCount=" + this.o + ", customVersion='" + this.p + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
