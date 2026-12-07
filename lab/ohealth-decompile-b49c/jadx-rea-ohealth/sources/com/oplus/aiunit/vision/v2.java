package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATDialSyncStatus;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class v2 extends p2 {
    public ATDialSyncStatus e;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = ATDialSyncStatus.getSyncStatus(j(byteBufferOrder.get()));
        } catch (Exception unused) {
        }
    }

    public ATDialSyncStatus l() {
        return this.e;
    }

    public String toString() {
        return "ATDialSyncStatusData{status=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }
}
