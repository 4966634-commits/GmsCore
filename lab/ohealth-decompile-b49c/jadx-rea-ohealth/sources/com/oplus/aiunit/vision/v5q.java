package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSErrorCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class v5q {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public static int a(byte b) {
        return ((b == 1 || b == 6) ? LSErrorCode.LowBattery : b == 2 ? LSErrorCode.VersionNotMatch : b == 3 ? LSErrorCode.FileHeaderError : LSErrorCode.Unknown).getCode();
    }

    public static v5q b(byte[] bArr) {
        v5q v5qVar = new v5q();
        v5qVar.a = bArr[3] & 255;
        v5qVar.b = bArr[4] & 255;
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 5, bArr2, 0, 4);
        v5qVar.c = o3q.C(bArr2);
        System.arraycopy(bArr, 9, bArr2, 0, 4);
        v5qVar.d = o3q.C(bArr2);
        System.arraycopy(bArr, 13, bArr2, 0, 4);
        int iC = o3q.C(bArr2);
        v5qVar.e = iC;
        v5qVar.f = (int) (((v5qVar.d - v5qVar.c) / iC) * 100.0f);
        return v5qVar;
    }

    public static List d(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (length > i) {
            byte[] bArr2 = new byte[20];
            i2++;
            int i3 = 2;
            bArr2[0] = 2;
            bArr2[1] = (byte) (i2 & 255);
            if (i == 0) {
                bArr2[2] = (byte) (length & 255);
            } else {
                i3 = 1;
            }
            int i4 = i3 + 1;
            int iMin = Math.min(20 - i4, length - i);
            System.arraycopy(bArr, i, bArr2, i4, iMin);
            i += iMin;
            arrayList.add(bArr2);
        }
        return arrayList;
    }

    public static byte[] e(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        int iC = o3q.c(byteBufferOrder.get());
        o3q.c(byteBufferOrder.get());
        int iC2 = o3q.c(byteBufferOrder.get());
        byte[] bArr2 = new byte[iC2 + 1];
        bArr2[0] = (byte) iC;
        byteBufferOrder.get(bArr2, 1, iC2);
        return bArr2;
    }

    public String c() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Upgrade Info = [ ");
        stringBuffer.append("MaxFrames:" + this.a + " ;");
        stringBuffer.append("MaxCacheFrames:" + this.b + " ;");
        stringBuffer.append("StartAddress:" + this.c + " ;");
        stringBuffer.append("OffsetAddress:" + this.d + " ;");
        stringBuffer.append("FileLenght:" + this.e + " ;");
        StringBuilder sb = new StringBuilder();
        sb.append("UpgradeProgress:");
        sb.append(this.f);
        stringBuffer.append(sb.toString());
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    public String toString() {
        return "A5OtaPacket [deviceReceiveFrameMaxEveryBlock=" + this.a + ", deviceFrameMax=" + this.b + ", upgradFileStart=" + this.c + ", upgradFileOffset=" + this.d + ", upgradFileLenght=" + this.e + ", upgradPregress=" + this.f + "]";
    }
}
