package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.tracker.ATExerciseType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class a3 extends p2 {
    public ATExerciseType e;
    public int f;
    public int g;
    public int h;
    public long i;
    public long j;
    public int k;
    public int l;
    public float m;
    public int n;
    public int o;
    public float p;
    public float q;
    public int r;
    public int s;
    public int t;
    public int u;
    public List v;
    public int w;
    public float[] x;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null || bArr2.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            int iJ = j(byteBufferOrder.get());
            this.a = iJ;
            if (iJ == 226) {
                q(bArr);
                return;
            }
            if (iJ == 20) {
                t(bArr);
                return;
            }
            int length = this.b.length - 1;
            byte[] bArr3 = new byte[length];
            byteBufferOrder.get(bArr3, 0, length);
            r(bArr3);
        } catch (Exception unused) {
        }
    }

    public final float l(int i) {
        if (i == -1) {
            return 0.0f;
        }
        return (float) (Math.round(((float) (i * 0.1d)) * 10.0f) * 0.1d);
    }

    public final int m(int i) {
        if (i == -1) {
            return 0;
        }
        return i;
    }

    public final float n(int i) {
        if (i == 65535) {
            return 0.0f;
        }
        return (float) (i * 0.01d);
    }

    public final int o(int i) {
        if (i == 16777215) {
            return 0;
        }
        return i;
    }

    public final int p(int i) {
        if (i == 255) {
            return 0;
        }
        return i;
    }

    public final void q(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        this.a = j(byteBufferOrder.get());
        this.e = ATExerciseType.getDataType(j(byteBufferOrder.get()));
        this.f = j(byteBufferOrder.get());
        this.g = (this.e.getValue() == 1 || this.e.getValue() == 4) ? byteBufferOrder.getInt() : k(byteBufferOrder.getShort());
        if (this.e.getValue() == 1) {
            int length = bArr.length - 7;
            byte[] bArr2 = new byte[length];
            byteBufferOrder.get(bArr2, 0, length);
            r(bArr2);
            return;
        }
        if (this.e.getValue() == 4) {
            int length2 = bArr.length - 7;
            byte[] bArr3 = new byte[length2];
            byteBufferOrder.get(bArr3, 0, length2);
            s(bArr3);
            return;
        }
        boolean z = (this.g & 1) == 1;
        this.h = j(byteBufferOrder.get());
        this.i = byteBufferOrder.getInt();
        int iPosition = byteBufferOrder.position();
        int length3 = bArr.length - iPosition;
        System.arraycopy(bArr, iPosition, new byte[length3], 0, length3);
        this.v = new ArrayList();
        for (int i = this.h; i > 1; i--) {
            this.v.add(new e3(0, byteBufferOrder.getInt()));
            this.v.add(new e3(1, byteBufferOrder.getInt()));
        }
        this.j = byteBufferOrder.getInt();
        this.k = k(byteBufferOrder.getShort());
        this.l = 0;
        int value = this.e.getValue();
        ATExerciseType aTExerciseType = ATExerciseType.Cycling;
        if (value != aTExerciseType.getValue() && this.e.getValue() != ATExerciseType.IndoorCycling.getValue()) {
            byte[] bArr4 = new byte[4];
            byteBufferOrder.get(bArr4, 1, 3);
            this.l = o(c(bArr4, ByteOrder.BIG_ENDIAN));
        }
        int i2 = byteBufferOrder.getInt();
        this.m = l(i2);
        System.err.println("calories value >> " + String.format("%X", Integer.valueOf(i2)) + ">> parse value" + this.m);
        this.n = j(byteBufferOrder.get());
        this.o = j(byteBufferOrder.get());
        this.p = n(k(byteBufferOrder.getShort()));
        this.q = n(k(byteBufferOrder.getShort()));
        this.r = m(byteBufferOrder.getInt());
        if (!z) {
            this.s = 0;
            this.t = 0;
        } else if (this.e.getValue() == aTExerciseType.getValue() || this.e.getValue() == ATExerciseType.IndoorCycling.getValue()) {
            this.s = 0;
            this.t = 0;
        } else {
            this.s = p(j(byteBufferOrder.get()));
            this.t = p(j(byteBufferOrder.get()));
        }
    }

    public final void r(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        this.h = j(byteBufferOrder.get());
        this.i = byteBufferOrder.getInt();
        int iPosition = byteBufferOrder.position();
        int length = bArr.length - iPosition;
        System.arraycopy(bArr, iPosition, new byte[length], 0, length);
        this.v = new ArrayList();
        for (int i = this.h; i > 1; i--) {
            this.v.add(new e3(0, byteBufferOrder.getInt()));
            this.v.add(new e3(1, byteBufferOrder.getInt()));
        }
        this.j = byteBufferOrder.getInt();
        this.k = k(byteBufferOrder.getShort());
        byte[] bArr2 = new byte[4];
        byteBufferOrder.get(bArr2, 1, 3);
        this.l = c(bArr2, ByteOrder.BIG_ENDIAN);
        this.m = o3q.u(byteBufferOrder.getInt());
        this.n = j(byteBufferOrder.get());
        this.o = j(byteBufferOrder.get());
        this.s = j(byteBufferOrder.get());
        this.t = j(byteBufferOrder.get());
        this.p = 0.0f;
        this.q = 0.0f;
    }

    public final void s(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        this.i = byteBufferOrder.getInt();
        this.j = byteBufferOrder.getInt();
        this.k = k(byteBufferOrder.getShort());
        this.u = k(byteBufferOrder.getShort());
        this.m = (float) (byteBufferOrder.getInt() * 0.1d);
    }

    public final void t(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        this.a = j(byteBufferOrder.get());
        this.e = ATExerciseType.getDataType(j(byteBufferOrder.get()));
        this.f = j(byteBufferOrder.get());
        this.i = byteBufferOrder.getInt();
        this.j = byteBufferOrder.getInt();
        this.k = k(byteBufferOrder.getShort());
        this.l = o(byteBufferOrder.getInt());
        this.r = m(byteBufferOrder.getInt());
        this.m = l(k(byteBufferOrder.getShort()));
        this.o = j(byteBufferOrder.get());
        this.n = j(byteBufferOrder.get());
        this.t = k(byteBufferOrder.getShort());
        this.w = j(byteBufferOrder.get());
        this.q = n(k(byteBufferOrder.getShort()));
        float[] fArr = new float[5];
        this.x = fArr;
        fArr[0] = (float) (k(byteBufferOrder.getShort()) * 0.1d);
        this.x[1] = (float) (k(byteBufferOrder.getShort()) * 0.1d);
        this.x[2] = (float) (k(byteBufferOrder.getShort()) * 0.1d);
        this.x[3] = (float) (k(byteBufferOrder.getShort()) * 0.1d);
        this.x[4] = (float) (k(byteBufferOrder.getShort()) * 0.1d);
    }

    public String toString() {
        return "ATExerciseData{category=" + this.e + ", mode=" + this.f + ", flag=" + this.g + ", pausesCount=" + this.h + ", startUtc=" + this.i + ", stopUtc=" + this.j + ", time=" + this.k + ", step=" + this.l + ", calories=" + this.m + ", maxHeartRate=" + this.n + ", avgHeartRate=" + this.o + ", maxSpeed=" + this.p + ", avgSpeed=" + this.q + ", distance=" + this.r + ", maxStepFrequency=" + this.s + ", avgStepFrequency=" + this.t + ", numOfSwimming=" + this.u + ", exerciseStatus=" + this.v + ", avgStride=" + this.w + ", heartRateZoneTimeRatio=" + Arrays.toString(this.x) + AbstractJsonLexerKt.END_OBJ;
    }
}
