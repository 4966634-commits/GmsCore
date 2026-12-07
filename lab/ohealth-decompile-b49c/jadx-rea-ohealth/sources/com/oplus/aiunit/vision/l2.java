package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATConfigQueryCmd;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class l2 extends p2 {
    public ATConfigQueryCmd e;
    public zpa f;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        m2 m2Var;
        zpa y2Var;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = ATConfigQueryCmd.getConfigQueryItem(j(byteBufferOrder.get()));
            int length = bArr.length - byteBufferOrder.position();
            byte[] bArr2 = new byte[length];
            byteBufferOrder.get(bArr2, 0, length);
            ATConfigQueryCmd aTConfigQueryCmd = this.e;
            if (aTConfigQueryCmd == ATConfigQueryCmd.Flash) {
                y2Var = new i3(bArr2);
            } else if (aTConfigQueryCmd == ATConfigQueryCmd.UserInfo) {
                y2Var = new r4(bArr2);
            } else if (aTConfigQueryCmd == ATConfigQueryCmd.SedentaryRemind) {
                y2Var = new c4(bArr2);
            } else {
                if (aTConfigQueryCmd != ATConfigQueryCmd.IncomingCallRemind) {
                    if (aTConfigQueryCmd == ATConfigQueryCmd.VibrationIntensity || aTConfigQueryCmd == ATConfigQueryCmd.DisplayBrightness) {
                        m2Var = new m2(aTConfigQueryCmd, bArr2);
                    } else if (aTConfigQueryCmd == ATConfigQueryCmd.AlarmClock) {
                        y2Var = new y2(bArr2);
                    } else if (aTConfigQueryCmd != ATConfigQueryCmd.Settings) {
                        return;
                    } else {
                        m2Var = new m2(aTConfigQueryCmd, bArr2);
                    }
                    this.f = m2Var;
                    return;
                }
                y2Var = new w3(bArr2);
            }
            this.f = y2Var;
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATConfigItemData{item=" + this.e + ", setting=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
