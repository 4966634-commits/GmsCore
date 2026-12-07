package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class a2 extends p2 {
    public int e;
    public int f;
    public boolean g;
    public String h;
    public String i;

    public a2() {
        super(null);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            this.f = j(byteBufferOrder.get());
            boolean z = true;
            if (j(byteBufferOrder.get()) != 1) {
                z = false;
            }
            this.g = z;
            this.h = j(byteBufferOrder.get()) + ":" + j(byteBufferOrder.get());
            this.i = j(byteBufferOrder.get()) + ":" + j(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATBacklightData{daytimeBrightness=" + this.e + ", nightBrightness=" + this.f + ", enable=" + this.g + ", startTime='" + this.h + "', endTime='" + this.i + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
