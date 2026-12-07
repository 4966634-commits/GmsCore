package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class q3 extends p2 {
    public int e;
    public List f;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            this.f = new ArrayList();
            do {
                int iJ = j(byteBufferOrder.get());
                int iJ2 = j(byteBufferOrder.get());
                int iJ3 = j(byteBufferOrder.get());
                byte[] bArr2 = new byte[12];
                byteBufferOrder.get(bArr2, 0, 12);
                String strF = o3q.F(bArr2);
                byteBufferOrder.get();
                p3 p3Var = new p3();
                p3Var.a(iJ);
                p3Var.c(iJ2);
                p3Var.d(iJ3);
                p3Var.b(strF);
                this.f.add(p3Var);
            } while (this.b.length - byteBufferOrder.position() >= 16);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATIotDeviceInfo{count=" + this.e + ", iotDevices=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
