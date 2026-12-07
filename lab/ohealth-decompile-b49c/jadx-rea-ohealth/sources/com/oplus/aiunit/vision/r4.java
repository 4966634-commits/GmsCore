package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSUserGender;
import com.lifesense.plugin.ble.data.tracker.setting.ATEncourageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class r4 extends zpa {
    public String b;
    public float c;
    public float d;
    public int e;
    public LSUserGender f;
    public ATEncourageType g;
    public float h;
    public int i;
    public boolean j;

    public r4(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferWrap.order(byteOrder);
            byte[] bArr2 = new byte[4];
            byteBufferOrder.get(bArr2, 0, 4);
            this.d = o3q.u(o3q.o(bArr2, byteOrder));
            byteBufferOrder.get(new byte[4], 0, 4);
            this.c = o3q.u(o3q.o(bArr2, byteOrder));
            this.g = ATEncourageType.getTargetState(o3q.c(byteBufferOrder.get()));
            byte[] bArr3 = new byte[4];
            byteBufferOrder.get(bArr3, 0, 4);
            if (this.g == ATEncourageType.Step) {
                this.h = o3q.o(bArr3, byteOrder);
            } else {
                this.h = o3q.u(o3q.o(bArr3, byteOrder));
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        String str = this.b;
        return (str == null || !str.equalsIgnoreCase("M5")) ? c() : b();
    }

    public final byte[] b() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) getCmd());
        byteBufferOrder.put((byte) this.e);
        byteBufferOrder.put((byte) (this.f == LSUserGender.Male ? 1 : 0));
        byte[] bArrS = {-1, 0, 2, 88};
        byte[] bArrS2 = {-2, 0, 0, -81};
        float f = this.d;
        if (f > 0.0f) {
            if (f > 300.0f) {
                f = 300.0f;
            }
            if (f < 5.0f) {
                f = 5.0f;
            }
            bArrS = o3q.s(o3q.f(f));
        }
        float f2 = this.c;
        if (f2 > 0.0f) {
            if (f2 > 3.0f) {
                f2 = 3.0f;
            }
            if (f2 < 0.5d) {
                f2 = 0.5f;
            }
            bArrS2 = o3q.s(o3q.f(f2));
        }
        byteBufferOrder.put(bArrS);
        byteBufferOrder.put(bArrS2);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    public final byte[] c() {
        byte[] bArr = new byte[15];
        bArr[0] = (byte) getCmd();
        bArr[1] = 0;
        if (h()) {
            bArr[1] = 1;
        }
        if (g() > 0.0f) {
            float fG = g();
            if (fG > 300.0f) {
                fG = 300.0f;
            }
            if (fG < 5.0f) {
                fG = 5.0f;
            }
            byte[] bArrS = o3q.s(o3q.f(fG));
            bArr[2] = bArrS[0];
            bArr[3] = bArrS[1];
            bArr[4] = bArrS[2];
            bArr[5] = bArrS[3];
        } else {
            bArr[2] = -1;
            bArr[3] = 0;
            bArr[4] = 2;
            bArr[5] = 88;
        }
        if (d() > 0.0f) {
            float fD = d();
            if (fD > 3.0f) {
                fD = 3.0f;
            }
            if (fD < 0.5d) {
                fD = 0.5f;
            }
            byte[] bArrS2 = o3q.s(o3q.f(fD));
            bArr[6] = bArrS2[0];
            bArr[7] = bArrS2[1];
            bArr[8] = bArrS2[2];
            bArr[9] = bArrS2[3];
        } else {
            bArr[6] = -2;
            bArr[7] = 0;
            bArr[8] = 0;
            bArr[9] = -81;
        }
        ATEncourageType aTEncourageTypeE = e();
        bArr[10] = (byte) (aTEncourageTypeE == null ? 0 : aTEncourageTypeE.getValue());
        byte[] bArrS3 = new byte[4];
        String strG = e() == ATEncourageType.Step ? o3q.g(Long.toHexString((int) f()), 8) : (e() == ATEncourageType.Calories || e() == ATEncourageType.Distance || e() == ATEncourageType.ExerciseAmount) ? o3q.f(f()) : "";
        if (strG != null && strG.length() > 1) {
            bArrS3 = o3q.s(strG);
        }
        bArr[11] = bArrS3[0];
        bArr[12] = bArrS3[1];
        bArr[13] = bArrS3[2];
        bArr[14] = bArrS3[3];
        return bArr;
    }

    public float d() {
        return this.c;
    }

    public ATEncourageType e() {
        return this.g;
    }

    public float f() {
        return this.h;
    }

    public float g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        String str = this.b;
        return (str == null || !str.equalsIgnoreCase("M5")) ? 104 : 181;
    }

    public boolean h() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATUserInfoSetting{productModel='" + this.b + "', height=" + this.c + ", weight=" + this.d + ", age=" + this.e + ", userGender=" + this.f + ", targetState=" + this.g + ", targetValue=" + this.h + ", previousSteps=" + this.i + ", isClearData=" + this.j + AbstractJsonLexerKt.END_OBJ;
    }
}
