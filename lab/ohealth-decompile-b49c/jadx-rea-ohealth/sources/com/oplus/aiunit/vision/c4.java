package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATVibrationMode;
import com.lifesense.plugin.ble.data.tracker.setting.ATWeekDay;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class c4 extends zpa {
    public boolean b;
    public List c;

    /* JADX WARN: Multi-variable type inference failed */
    public c4(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int i = 1;
            boolean z = o3q.c(byteBufferOrder.get()) == 1;
            this.b = z;
            if (z) {
                int iC = o3q.c(byteBufferOrder.get());
                this.c = new ArrayList();
                int i2 = 0;
                while (i2 < iC) {
                    int iC2 = o3q.c(byteBufferOrder.get());
                    boolean z2 = o3q.c(byteBufferOrder.get()) == i ? i : 0;
                    String str = o3q.c(byteBufferOrder.get()) + ":" + o3q.c(byteBufferOrder.get());
                    String str2 = o3q.c(byteBufferOrder.get()) + ":" + o3q.c(byteBufferOrder.get());
                    int iC3 = o3q.c(byteBufferOrder.get());
                    int iC4 = o3q.c(byteBufferOrder.get());
                    ATVibrationMode vibrationMode = ATVibrationMode.getVibrationMode(o3q.c(byteBufferOrder.get()));
                    int iC5 = o3q.c(byteBufferOrder.get());
                    int iC6 = o3q.c(byteBufferOrder.get());
                    int iC7 = o3q.c(byteBufferOrder.get());
                    b4 b4Var = new b4();
                    b4Var.n(iC2);
                    b4Var.u(iC5);
                    b4Var.s(iC6);
                    b4Var.t(iC7);
                    b4Var.m(str2);
                    b4Var.q(str);
                    b4Var.l(z2);
                    b4Var.p(iC3);
                    b4Var.r(vibrationMode);
                    b4Var.o(ATWeekDay.toWeekDay(iC4));
                    this.c.add(b4Var);
                    i2++;
                    i = 1;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        if (!this.b) {
            return new byte[]{(byte) getCmd(), 1, 0};
        }
        List list = this.c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        int size = this.c.size() < 3 ? this.c.size() : 3;
        byte[] bArr = new byte[(size * 12) + 4];
        bArr[0] = (byte) getCmd();
        bArr[1] = 1;
        bArr[2] = 1;
        bArr[3] = (byte) size;
        int i = 4;
        for (int i2 = 0; i2 < size; i2++) {
            bArr[i + i2] = (byte) i2;
            int i3 = i + 1;
            b4 b4Var = (b4) this.c.get(i2);
            if (b4Var != null) {
                int i4 = i3 + i2;
                bArr[i4] = 0;
                if (b4Var.k()) {
                    bArr[i4] = 1;
                }
                String strF = b4Var.f();
                String strC = b4Var.c();
                bArr[i + 2 + i2] = (byte) x6q.b(strF);
                bArr[i + 3 + i2] = (byte) x6q.g(strF);
                bArr[i + 4 + i2] = (byte) x6q.b(strC);
                bArr[i + 5 + i2] = (byte) x6q.g(strC);
                int i5 = i + 6;
                int iL = x6q.l(strF, strC);
                if (iL < 0) {
                    iL = 0;
                } else if (b4Var.e() < iL) {
                    iL = b4Var.e();
                }
                bArr[i5 + i2] = (byte) iL;
                bArr[i + 7 + i2] = x6q.a(b4Var.d());
                bArr[i + 8 + i2] = (byte) b4Var.g().getValue();
                bArr[i + 9 + i2] = (byte) (b4Var.j() <= 60 ? b4Var.j() : 60);
                bArr[i + 10 + i2] = (byte) b4Var.h();
                i += 11;
                bArr[i + i2] = (byte) b4Var.i();
            } else {
                i = i3;
            }
        }
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        return 110;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATSedentarySetting{statusOfAll=" + this.b + ", sedentaryItems=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
