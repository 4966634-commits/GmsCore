package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public abstract class p2 implements mu9 {
    public int a;
    public byte[] b;
    public String c;
    public String d;

    public p2(byte[] bArr) {
        this.b = bArr;
        a(bArr);
    }

    public int b(byte[] bArr, ByteOrder byteOrder) {
        int i;
        int i2;
        int i3 = 0;
        try {
            if (ByteOrder.BIG_ENDIAN.equals(byteOrder)) {
                i = (bArr[0] & 255) << 8;
                i2 = bArr[1] & 255;
            } else {
                i = bArr[0] & 255;
                i2 = (bArr[1] & 255) << 8;
            }
            i3 = i2 | i;
            return i3;
        } catch (Exception unused) {
            return i3;
        }
    }

    public int c(byte[] bArr, ByteOrder byteOrder) {
        try {
            return ByteBuffer.wrap(bArr).order(byteOrder).getInt();
        } catch (Exception unused) {
            return 0;
        }
    }

    public String d(float[] fArr) {
        if (fArr == null || fArr.length <= 0) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (float f : fArr) {
            stringBuffer.append(f + ";");
        }
        return stringBuffer.toString();
    }

    public String e(long j) {
        return j > 0 ? o2.a.format(new Date(j * 1000)) : AbstractJsonLexerKt.NULL;
    }

    public int f() {
        return this.a;
    }

    public String g(List list) {
        if (list == null || list.size() <= 0) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = new ArrayList(list).iterator();
        while (it.hasNext()) {
            stringBuffer.append(((Integer) it.next()) + ";");
        }
        return stringBuffer.toString();
    }

    public void h(String str) {
        this.d = str;
    }

    public void i(String str) {
        this.c = str;
    }

    public int j(byte b) {
        return b & 255;
    }

    public int k(short s) {
        return 65535 & s;
    }
}
