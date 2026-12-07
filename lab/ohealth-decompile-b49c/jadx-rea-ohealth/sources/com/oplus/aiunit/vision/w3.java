package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATMessageRemindType;
import com.lifesense.plugin.ble.data.tracker.setting.ATVibrationMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class w3 extends zpa {
    public ATMessageRemindType b;
    public boolean c;
    public int d;
    public ATVibrationMode e;
    public int f;
    public int g;
    public int h;

    public w3(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            boolean z = true;
            if (o3q.c(byteBufferOrder.get()) != 1) {
                z = false;
            }
            this.c = z;
            this.d = o3q.c(byteBufferOrder.get());
            this.e = ATVibrationMode.getVibrationMode(o3q.c(byteBufferOrder.get()));
            this.f = o3q.c(byteBufferOrder.get());
            this.g = o3q.c(byteBufferOrder.get());
            this.h = o3q.c(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        if (this.b == null) {
            return null;
        }
        return this.c ? new byte[]{(byte) getCmd(), (byte) this.b.getValue(), 1, (byte) this.d, (byte) this.e.getValue(), (byte) this.f, (byte) this.g, (byte) this.h} : new byte[]{(byte) getCmd(), (byte) this.b.getValue(), 0};
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = 106;
        return 106;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATMessageReminder{msgType=" + this.b + ", enable=" + this.c + ", vibrationDelay=" + this.d + ", vibrationMode=" + this.e + ", vibrationTime=" + this.f + ", vibrationStrength1=" + this.g + ", vibrationStrength2=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
