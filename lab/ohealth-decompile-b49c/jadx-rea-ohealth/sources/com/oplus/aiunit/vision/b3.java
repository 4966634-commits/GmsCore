package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATExerciseType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class b3 extends l3 {
    public ATExerciseType l;
    public int m;

    @Override // com.oplus.aiunit.vision.l3, com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            int iJ = j(byteBufferOrder.get());
            this.a = iJ;
            if (iJ == 229) {
                this.l = ATExerciseType.getDataType(j(byteBufferOrder.get()));
                this.m = j(byteBufferOrder.get());
            } else {
                this.l = ATExerciseType.Running;
            }
            long j = byteBufferOrder.getInt();
            this.f = j;
            this.c = e(j);
            this.g = j(byteBufferOrder.get()) * 5;
            this.h = k(byteBufferOrder.getShort());
            this.i = k(byteBufferOrder.getShort());
            int iPosition = byteBufferOrder.position();
            byte[] bArr3 = this.b;
            int length = bArr3.length - iPosition;
            byte[] bArr4 = new byte[length];
            System.arraycopy(bArr3, iPosition, bArr4, 0, length);
            this.j = new ArrayList();
            for (int i = 0; i < this.i; i++) {
                this.j.add(i, Integer.valueOf(j(bArr4[i])));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.l3
    public String toString() {
        return "ATExerciseHeartRate{, category=" + this.l + ", mode=" + this.m + ", type=" + this.e + ", utc=" + this.f + ", offset=" + this.g + ", remainCount=" + this.h + ", dataSize=" + this.i + ", heartRates=" + g(this.j) + ", cmd=" + this.a + ", measureTime=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
