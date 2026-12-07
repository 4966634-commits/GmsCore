package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.setting.ATFunctionType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class w2 extends k2 {
    public boolean b;
    public String c;
    public String d;
    public boolean e;
    public List f;

    public w2(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 20;
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int iC = o3q.c(byteBufferOrder.get());
            this.b = (iC & 1) == 1;
            this.e = (iC & 2) == 2;
            this.c = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
            this.d = String.format("%02d:%02d", Integer.valueOf(o3q.c(byteBufferOrder.get())), Integer.valueOf(o3q.c(byteBufferOrder.get())));
            int i = byteBufferOrder.getInt();
            ArrayList arrayList = new ArrayList();
            j3 j3Var = new j3(false, ATFunctionType.ScreenPowerOn);
            j3 j3Var2 = new j3(false, ATFunctionType.IncomingCall);
            j3 j3Var3 = new j3(false, ATFunctionType.MessageRemind);
            if ((i & 1) == 1) {
                j3Var.d(true);
            }
            if ((i & 2) == 2) {
                j3Var2.d(true);
            }
            if ((i & 4) == 4) {
                j3Var3.d(true);
            }
            arrayList.add(j3Var);
            arrayList.add(j3Var2);
            arrayList.add(j3Var3);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.a);
        byteBufferOrder.put((byte) 13);
        boolean z = this.b;
        int i = z;
        if (this.e) {
            i = (z ? 1 : 0) | 2;
        }
        byteBufferOrder.put((byte) i);
        byte b = (byte) x6q.b(this.c);
        byte bG = (byte) x6q.g(this.c);
        byteBufferOrder.put(b);
        byteBufferOrder.put(bG);
        byte b2 = (byte) x6q.b(this.d);
        byte bG2 = (byte) x6q.g(this.d);
        byteBufferOrder.put(b2);
        byteBufferOrder.put(bG2);
        byteBufferOrder.putInt(c());
        byteBufferOrder.putInt(0);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public final int c() {
        List list = this.f;
        int i = 0;
        if (list != null && list.size() != 0) {
            for (j3 j3Var : this.f) {
                if (j3Var.b() == ATFunctionType.ScreenPowerOn) {
                    i |= j3Var.c() ? 1 : 0;
                }
                if (ATFunctionType.IncomingCall == j3Var.b() && j3Var.c()) {
                    i |= 2;
                }
                if (ATFunctionType.MessageRemind == j3Var.b() && j3Var.c()) {
                    i |= 4;
                }
            }
        }
        return i;
    }

    public String toString() {
        return "ATDisturbMode{startTime='" + this.c + "', endsTime='" + this.d + "', status=" + this.b + ", functions=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
