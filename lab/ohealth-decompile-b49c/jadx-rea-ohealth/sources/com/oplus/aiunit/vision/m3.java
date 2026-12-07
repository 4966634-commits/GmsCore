package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATWatchPage;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class m3 extends k2 {
    public ATWatchPage b;

    public m3(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 4;
        try {
            this.b = ATWatchPage.getPage(o3q.c(ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).get()));
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return new byte[]{(byte) this.a, 1, (byte) this.b.getCommand()};
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATHotkeyPage{page=" + this.b + ", type=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
