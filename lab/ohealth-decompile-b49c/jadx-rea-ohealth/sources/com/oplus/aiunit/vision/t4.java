package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.config.ATDisplayItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class t4 extends k2 {
    public int b;
    public List c;

    public t4(byte[] bArr) {
        this.b = 1;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 10;
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.b = o3q.c(byteBufferOrder.get());
            o3q.c(byteBufferOrder.get());
            int i = byteBufferOrder.getInt();
            this.c = new ArrayList();
            for (ATDisplayItem aTDisplayItem : ATDisplayItem.values()) {
                if ((aTDisplayItem.getValue() & i) == aTDisplayItem.getValue()) {
                    this.c.add(aTDisplayItem);
                }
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
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.a);
        byteBufferOrder.put((byte) 6);
        byteBufferOrder.put((byte) this.b);
        byteBufferOrder.put((byte) this.c.size());
        Iterator it = this.c.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((ATDisplayItem) it.next()).getValue();
        }
        byteBufferOrder.putInt(value);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATWatchFace{index=" + this.b + ", items=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
