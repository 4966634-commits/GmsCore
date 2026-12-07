package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATExerciseType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class z2 extends p2 {
    public ATExerciseType e;
    public int f;
    public long g;
    public int h;
    public int i;
    public int j;
    public float[] k;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            int iJ = j(byteBufferOrder.get());
            this.a = iJ;
            if (iJ == 230) {
                this.e = ATExerciseType.getDataType(j(byteBufferOrder.get()));
                this.f = j(byteBufferOrder.get());
            }
            long j = byteBufferOrder.getInt();
            this.g = j;
            this.c = e(j);
            this.h = j(byteBufferOrder.get()) * 5;
            this.i = k(byteBufferOrder.getShort());
            this.j = k(byteBufferOrder.getShort());
            int iPosition = byteBufferOrder.position();
            byte[] bArr3 = this.b;
            int length = bArr3.length - iPosition;
            byte[] bArr4 = new byte[length];
            System.arraycopy(bArr3, iPosition, bArr4, 0, length);
            this.k = new float[this.j];
            int i = 0;
            int i2 = 0;
            do {
                System.arraycopy(bArr4, i, new byte[2], 0, 2);
                this.k[i2] = (float) (b(r5, ByteOrder.BIG_ENDIAN) * 0.1d);
                i += 2;
                i2++;
            } while (length - i > 0);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATExerciseCalories{, category=" + this.e + ", mode=" + this.f + ", utc=" + this.g + ", offset=" + this.h + ", remainCount=" + this.i + ", dataSize=" + this.j + ", calories=" + d(this.k) + ", cmd=" + this.a + ", measureTime=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
