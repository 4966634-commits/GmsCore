package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATExerciseType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class c3 extends p2 {
    public int e;
    public int f;
    public ATExerciseType g;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            this.f = j(byteBufferOrder.get());
            this.g = ATExerciseType.getDataType(j(byteBufferOrder.get()));
        } catch (Exception unused) {
        }
    }

    public int l() {
        return this.e;
    }

    public String toString() {
        return "ATExerciseNotify{flag=" + this.e + ", status=" + this.f + ", category=" + this.g + ", cmd=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
