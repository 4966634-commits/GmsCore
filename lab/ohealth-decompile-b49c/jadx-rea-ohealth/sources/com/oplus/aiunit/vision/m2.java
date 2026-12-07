package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.health.watch.watchface.proto.Proto;
import com.lifesense.plugin.ble.data.tracker.setting.ATConfigQueryCmd;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class m2 extends zpa {
    public List b;

    public m2(ATConfigQueryCmd aTConfigQueryCmd, byte[] bArr) {
        nu9 s4Var;
        ArrayList arrayList;
        try {
            if (aTConfigQueryCmd == ATConfigQueryCmd.DisplayBrightness) {
                s4Var = new f2(bArr);
                arrayList = new ArrayList();
            } else {
                if (aTConfigQueryCmd != ATConfigQueryCmd.VibrationIntensity) {
                    if (aTConfigQueryCmd == ATConfigQueryCmd.Settings) {
                        this.b = new ArrayList();
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
                        int iC = o3q.c(byteBufferOrder.get());
                        if (iC > 0) {
                            m4 m4Var = new m4();
                            do {
                                int iC2 = o3q.c(byteBufferOrder.get());
                                int iC3 = o3q.c(byteBufferOrder.get());
                                byte[] bArr2 = new byte[iC3];
                                byteBufferOrder.get(bArr2, 0, iC3);
                                k2 k2VarB = b(iC2, bArr2, m4Var);
                                if (k2VarB != null && !(k2VarB instanceof m4)) {
                                    this.b.add(k2VarB);
                                }
                                iC--;
                            } while (iC > 0);
                            if (m4Var.c() > 0 || m4Var.d() > 0) {
                                this.b.add(m4Var);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                s4Var = new s4(bArr);
                arrayList = new ArrayList();
            }
            this.b = arrayList;
            arrayList.add(s4Var);
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        List list = this.b;
        if (list == null || list.size() <= 0) {
            return null;
        }
        int length = 0;
        int iB = 0;
        for (k2 k2Var : this.b) {
            byte[] bArrA = k2Var.a();
            if (bArrA != null && bArrA.length > 0) {
                length += bArrA.length;
                iB += k2Var.b();
            }
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(length + 2).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) getCmd());
        byteBufferOrder.put((byte) iB);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            byte[] bArrA2 = ((k2) it.next()).a();
            if (bArrA2 != null && bArrA2.length > 0) {
                byteBufferOrder.put(bArrA2);
            }
        }
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    public final k2 b(int i, byte[] bArr, m4 m4Var) {
        if (3 == i) {
            return new f2(bArr);
        }
        if (2 == i) {
            return new s4(bArr);
        }
        if (14 == i || 13 == i) {
            byte b = bArr[0];
            m4Var.e(o3q.c(b));
            return m4Var;
        }
        if (19 == i) {
            return new y3(bArr);
        }
        if (20 == i) {
            return new w2(bArr);
        }
        if (32 == i) {
            return new e2(bArr);
        }
        if (10 == i) {
            return new t4(bArr);
        }
        if (4 == i) {
            return new m3(bArr);
        }
        if (8 == i || 6 == i || 7 == i || 5 == i) {
            return new t3(bArr, i);
        }
        if (21 == i) {
            return new k3(bArr);
        }
        if (22 == i) {
            return new b4(bArr);
        }
        Log.e("LS-BLE", "undefined config item = " + String.format("%02X", Integer.valueOf(i)));
        return null;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER;
        return Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATConfigItemSetting{items=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
