package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATDataQueryCmd;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class p4 extends p2 {
    public ATDataQueryCmd e;
    public int f;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = ATDataQueryCmd.getDataType(j(byteBufferOrder.get()));
            this.f = j(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public ATDataQueryCmd l() {
        return this.e;
    }

    public String toString() {
        return "ATUploadDoneNotify{dataType=" + this.e + ", reserved=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
