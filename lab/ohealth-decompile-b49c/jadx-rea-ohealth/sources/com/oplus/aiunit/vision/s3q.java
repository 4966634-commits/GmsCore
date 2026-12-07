package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSAppCategory;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class s3q extends ic0.c {
    public static int n;
    public int b = 4;
    public int c = 0;
    public int d = 0;
    public int e;
    public String f;
    public String g;
    public int h;
    public long i;
    public int j;
    public String k;
    public b6q l;
    public int m;

    public s3q(String str, String str2, int i) {
        this.f = str;
        this.g = str2;
        this.h = i;
        int i2 = n + 1;
        n = i2;
        this.e = i2;
        this.i = System.currentTimeMillis();
        this.m = 0;
    }

    public static String r(boolean z, int i, int i2) {
        StringBuilder sb;
        if (z) {
            sb = new StringBuilder();
            sb.append("01");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append("00");
            sb.append(i);
        }
        return sb.toString();
    }

    public b6q A() {
        return this.l;
    }

    public void B(int i) {
        this.d = i;
    }

    public void C(String str) {
        this.g = str;
    }

    public o3 D() {
        return null;
    }

    public int E() {
        return this.j;
    }

    public final byte[] F(int i) throws UnsupportedEncodingException {
        String str = this.g;
        if (str != null && str.length() != 0) {
            try {
                byte[] bytes = this.g.getBytes("utf-8");
                if (bytes.length <= i) {
                    return bytes;
                }
                byte[] bArr = new byte[i];
                System.arraycopy(bytes, 0, bArr, 0, i);
                return bArr;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public int G() {
        return this.b;
    }

    public int H() {
        return this.e;
    }

    public String I() {
        return this.f;
    }

    public String J() {
        return this.g;
    }

    public int K() {
        return this.h;
    }

    public byte[] L() throws UnsupportedEncodingException {
        String str = this.f;
        if (str == null) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes("utf-8");
            if (bytes == null || bytes.length <= 240) {
                return bytes;
            }
            byte[] bArr = new byte[240];
            System.arraycopy(bytes, 0, bArr, 0, 240);
            return bArr;
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public byte[] M() throws UnsupportedEncodingException {
        byte[] bArrL = L();
        if (bArrL == null) {
            return null;
        }
        byte[] bArr = new byte[bArrL.length + 13];
        bArr[0] = (byte) this.b;
        bArr[1] = (byte) this.c;
        byte[] bArrI = i((short) this.h);
        System.arraycopy(bArrI, 0, bArr, 2, bArrI.length);
        int length = bArrI.length;
        bArr[2 + length] = (byte) this.d;
        int i = length + 3;
        byte[] bArrO = o(this.e);
        System.arraycopy(bArrO, 0, bArr, i, bArrO.length);
        int length2 = i + bArrO.length;
        byte[] bArrI2 = i((short) bArrL.length);
        System.arraycopy(bArrI2, 0, bArr, length2, bArrI2.length);
        int length3 = length2 + bArrI2.length;
        System.arraycopy(bArrL, 0, bArr, length3, bArrL.length);
        int length4 = length3 + bArrL.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length4; i3++) {
            i2 += bArr[i3] & 255;
        }
        byte[] bArrI3 = i((short) i2);
        System.arraycopy(bArrI3, 0, bArr, length4, bArrI3.length);
        return bArr;
    }

    public String N() {
        if (LSAppCategory.IncomingCall.getValue() == this.h) {
            return "0001";
        }
        return "00" + H();
    }

    public int q() {
        return this.m;
    }

    public List s(u4q u4qVar) {
        if (u4qVar != null && u4qVar.q() == 161) {
            try {
                ArrayList arrayList = new ArrayList();
                List<byte[]> listH = h(F(u4qVar.s()), 250);
                int i = 1;
                for (byte[] bArr : listH) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocate(bArr.length + 13).order(ByteOrder.BIG_ENDIAN);
                    byteBufferOrder.put((byte) -63);
                    byteBufferOrder.put((byte) u4qVar.t());
                    byteBufferOrder.putInt(u4qVar.x());
                    byteBufferOrder.put((byte) listH.size());
                    byteBufferOrder.put((byte) i);
                    byteBufferOrder.put((byte) u4qVar.r());
                    byteBufferOrder.putShort((short) bArr.length);
                    byteBufferOrder.put(bArr);
                    byteBufferOrder.putShort((short) m(Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position())));
                    i++;
                    arrayList.add(Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position()));
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void t(int i) {
        this.m = i;
    }

    public String toString() {
        return "AncsMessage{type=" + this.b + ", category=" + this.c + ", count=" + this.d + ", id=" + this.e + ", title='" + this.f + "', content='" + this.g + "', appId=" + this.h + ", time=" + this.i + ", callState=" + this.j + ", imageInfo=" + ((Object) null) + ", resendCount=" + this.m + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(b6q b6qVar) {
        this.l = b6qVar;
    }

    public void v(String str) {
        this.k = str;
    }

    public String w() {
        return this.k;
    }

    public void x(int i) {
        this.j = i;
    }

    public void y(String str) {
        this.f = str;
    }

    public byte[] z(u4q u4qVar) {
        return null;
    }
}
