package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATEventClockState;
import com.lifesense.plugin.ble.data.tracker.setting.ATVibrationMode;
import com.lifesense.plugin.ble.data.tracker.setting.ATWeekDay;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class y2 extends zpa {
    public int b;
    public List c;

    public y2(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.b = o3q.c(byteBufferOrder.get());
            this.c = new ArrayList();
            for (int i = 0; i < this.b; i++) {
                x2 x2Var = new x2();
                int iC = o3q.c(byteBufferOrder.get());
                int iC2 = o3q.c(byteBufferOrder.get()) - 1;
                byte[] bArr2 = new byte[iC2];
                byteBufferOrder.get(bArr2, 0, iC2);
                byteBufferOrder.get();
                int iC3 = o3q.c(byteBufferOrder.get());
                if ((iC3 & 3) == 3) {
                    x3 x3Var = new x3();
                    x3Var.c(true);
                    x3Var.d(o3q.c(byteBufferOrder.get()));
                    x2Var.m(x3Var);
                }
                if ((iC3 & 5) == 5) {
                    i4 i4Var = new i4();
                    i4Var.e(true);
                    i4Var.f(o3q.c(byteBufferOrder.get()));
                    x2Var.v(i4Var);
                }
                String str = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
                int iC4 = o3q.c(byteBufferOrder.get());
                ATVibrationMode vibrationMode = ATVibrationMode.getVibrationMode(o3q.c(byteBufferOrder.get()));
                int iC5 = o3q.c(byteBufferOrder.get());
                int iC6 = o3q.c(byteBufferOrder.get());
                int iC7 = o3q.c(byteBufferOrder.get());
                x2Var.l(iC);
                x2Var.q(o3q.F(bArr2));
                x2Var.u(iC5);
                x2Var.s(iC6);
                x2Var.t(iC7);
                x2Var.p(str);
                x2Var.o(ATEventClockState.getClockState(iC3));
                x2Var.r(vibrationMode);
                x2Var.n(ATWeekDay.toWeekDay(iC4));
                this.c.add(x2Var);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        List list = this.c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList<byte[]> arrayList = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            arrayList.add(((x2) it.next()).w(getCmd()));
        }
        int size = arrayList.size();
        Iterator it2 = arrayList.iterator();
        int length = 0;
        while (it2.hasNext()) {
            length += ((byte[]) it2.next()).length;
        }
        int length2 = 2;
        byte[] bArr = new byte[length + 2];
        bArr[0] = (byte) getCmd();
        bArr[1] = (byte) size;
        for (byte[] bArr2 : arrayList) {
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = 163;
        return 163;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATEventClockSetting{count=" + this.b + ", clocks=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
