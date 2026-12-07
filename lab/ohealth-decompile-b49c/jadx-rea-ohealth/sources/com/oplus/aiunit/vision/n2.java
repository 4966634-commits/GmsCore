package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATControlCmd;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class n2 extends p2 {
    public ATControlCmd e;
    public int f;

    public n2(byte[] bArr) {
        super(bArr);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        ATControlCmd controlCmd;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            int iJ = j(byteBufferOrder.get());
            if ((iJ & 128) == 128) {
                this.f = iJ & 127;
                controlCmd = ATControlCmd.Volume;
            } else {
                this.f = 0;
                controlCmd = ATControlCmd.getControlCmd(iJ);
            }
            this.e = controlCmd;
        } catch (Exception unused) {
        }
    }

    public void l(ATControlCmd aTControlCmd) {
        this.e = aTControlCmd;
    }

    public String toString() {
        return "ATControlData{，controlCmd=" + this.e + ", volume=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
