package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes12.dex */
public class kun implements Cloneable {
    public int l;
    public byte[] m;
    public b n;
    public Handler o;
    public Runnable p;
    public z42 s;
    public jx6 t;
    public volatile int i = 20;
    public volatile int j = 10;
    public volatile int k = 20;
    public boolean q = false;
    public boolean r = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r6p.d("TLayer", "receive: timeout");
            kun.this.r = false;
            synchronized (kun.this) {
                try {
                    if (kun.this.s != null && kun.this.s.f() > 0) {
                        kun.this.q = true;
                        kun.this.u(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void a(kz0 kz0Var);
    }

    public final int e(int i, int i2, int i3) {
        if (i3 <= 131) {
            return 1;
        }
        return i == 0 ? i2 <= 125 ? 1 : 2 : i2 <= 124 ? 1 : 2;
    }

    public final synchronized void f(int i) {
        try {
            z42 z42Var = this.s;
            if (z42Var == null) {
                this.s = new z42(i);
            } else if (z42Var.c() < i) {
                r6p.d("TLayer", "checkBufferSize bufferExpand: old " + this.s.c() + " ,new " + i);
                byte[] bArrG = this.s.g();
                z42 z42Var2 = new z42(i);
                this.s = z42Var2;
                z42Var2.a(bArrG, 0, bArrG.length);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void g() {
        try {
            r6p.a("TLayer", "clean");
            z42 z42Var = this.s;
            if (z42Var != null) {
                z42Var.d();
            }
            p();
            this.o = null;
            this.m = null;
            this.l = -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public kun clone() {
        try {
            return (kun) super.clone();
        } catch (CloneNotSupportedException e) {
            r6p.b("TLayer", "CloneNotSupportedException: " + e.getMessage());
            return null;
        }
    }

    public final List<byte[]> j(kz0 kz0Var) {
        boolean z;
        kun kunVar = this;
        byte[] bArrE = null;
        if (kz0Var == null) {
            r6p.b("TLayer", "getFrameList: btCommand == null");
            return null;
        }
        byte[] bArrC = kz0Var.c();
        boolean zE = kz0Var.e();
        boolean zF = kz0Var.f();
        if (bArrC == null || bArrC.length == 0) {
            r6p.b("TLayer", "getFrameList: dataContent == null");
            return null;
        }
        if (kunVar.m()) {
            try {
                bArrE = yuh.g().e(bArrC, kunVar.t.c(), kunVar.t.b(), kunVar.t.a());
            } catch (Exception unused) {
                r6p.b("TLayer", "getFrameList: encrypt fail");
            }
            if (bArrE != null) {
                zF = kunVar.t.d();
                bArrC = bArrE;
            }
        }
        int i = kunVar.k;
        ArrayList arrayList = new ArrayList();
        int length = bArrC.length;
        int i2 = 0;
        int i3 = 0;
        byte b2 = 0;
        int i4 = 0;
        while (length > 0) {
            int iE = kunVar.e(i2, length, i);
            int i5 = i - iE;
            int i6 = i5 - 5;
            if (i2 != 0) {
                if (i2 > 0) {
                    i3 = i5 - 6;
                    if (length <= i3) {
                        b2 = 3;
                        i3 = length;
                    } else {
                        b2 = 2;
                    }
                }
                z = true;
            } else if (length <= i6) {
                i3 = length;
                b2 = 0;
                z = false;
            } else {
                i3 = i5 - 6;
                b2 = 1;
                z = true;
            }
            int i7 = z ? i3 + 3 : i3 + 2;
            int i8 = i7 + 1 + iE;
            byte[] bArr = new byte[i8 + 2];
            bArr[0] = -86;
            int i9 = i;
            if (i7 <= 127) {
                bArr[1] = (byte) (i7 & 127);
            } else {
                bArr[1] = (byte) ((i7 & 127) | 128);
                bArr[2] = (byte) ((i7 >>> 7) & 127);
            }
            byte b3 = zE ? (byte) 8 : (byte) 0;
            if (zF) {
                b3 = (byte) (b3 | 64);
            }
            byte b4 = (byte) (b3 | b2);
            bArr[iE + 1] = b4;
            bArr[iE + 2] = (byte) (b4 >> 8);
            int i10 = iE + 3;
            if (z) {
                bArr[i10] = (byte) (i2 & 255);
                i10 = iE + 4;
            }
            System.arraycopy(bArrC, i4, bArr, i10, i3);
            int iA = ei2.a(bArr, 0, i8);
            bArr[i8] = (byte) (iA & 255);
            bArr[i8 + 1] = (byte) ((iA >>> 8) & 255);
            arrayList.add(bArr);
            i2++;
            i4 += i3;
            length -= i3;
            kunVar = this;
            i = i9;
        }
        r6p.a("TLayer", "getFrameList: input " + bArrC.length + " to " + arrayList.size() + " frames");
        return arrayList;
    }

    public final void k(byte[] bArr, int i, int i2) {
        b bVar;
        kz0 kz0VarN = n(bArr, i, i2);
        if (kz0VarN == null || (bVar = this.n) == null) {
            return;
        }
        bVar.a(kz0VarN);
    }

    public final void l() {
        if (Looper.myLooper() != null && this.o == null) {
            this.o = new Handler(Looper.myLooper());
        }
        if (this.p == null) {
            this.p = new a();
        }
    }

    public final boolean m() {
        jx6 jx6Var = this.t;
        return jx6Var != null && jx6Var.d();
    }

    public final synchronized kz0 n(byte[] bArr, int i, int i2) {
        int i3;
        if (i2 - i < 6) {
            r6p.k("TLayer", "parseResponsePacket, length is invalid with data = " + im8.a(bArr));
            return null;
        }
        if (bArr[i] != -86) {
            r6p.k("TLayer", "strDataContentHex length is invalid with data = " + im8.a(bArr));
            return null;
        }
        int i4 = i + 1;
        byte b2 = bArr[i4];
        int i5 = b2 & 127;
        if ((b2 & ByteCompanionObject.MIN_VALUE) > 0) {
            i4 = i + 2;
            byte b3 = bArr[i4];
            if ((b3 & ByteCompanionObject.MIN_VALUE) > 0) {
                return null;
            }
            i3 = b3 & 127;
        } else {
            i3 = 0;
        }
        int i6 = (i3 << 7) | i5;
        if (this.k > 512 && i6 > this.k) {
            return null;
        }
        int i7 = bArr[i4 + 1] | (bArr[i4 + 2] << 8);
        boolean z = (i7 & 64) > 0;
        int i8 = i7 & 3;
        if (i8 == 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4 + 3, i2 - 2);
            if (z && m()) {
                r6p.a("TLayer", "parseLinkLayerPacket: data " + im8.a(bArrCopyOfRange));
                bArrCopyOfRange = yuh.g().c(bArrCopyOfRange, this.t.c(), this.t.b(), this.t.a());
                r6p.a("TLayer", "parseLinkLayerPacket: decrypt " + im8.a(bArrCopyOfRange));
            }
            kz0 kz0Var = new kz0(bArrCopyOfRange);
            kz0Var.h(z);
            return kz0Var;
        }
        int i9 = bArr[i4 + 3] & 255;
        int i10 = i4 + 4;
        r6p.a("TLayer", "parseLinkLayerPacket lastFsn=" + this.l + " fsn=" + i9 + " ,controlFSN=" + i8);
        if (i8 == 1) {
            this.l = i9;
            this.m = Arrays.copyOfRange(bArr, i10, i2 - 2);
            return null;
        }
        int i11 = this.l;
        if (i11 >= 0 && i9 != ((i11 + 1) & 255)) {
            r6p.b("TLayer", "parseLinkLayerPacket mLastFsn " + this.l);
            return null;
        }
        byte[] bArr2 = this.m;
        if (bArr2 == null) {
            r6p.d("TLayer", "parseLinkLayerPacket mReceiveDataCache == null");
            return null;
        }
        byte[] bArrC = new byte[((bArr2.length + i2) - i10) - 2];
        System.arraycopy(bArr2, 0, bArrC, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArrC, this.m.length, (i2 - i10) - 2);
        if (i8 != 3) {
            this.l = i9;
            this.m = bArrC;
            return null;
        }
        this.l = -1;
        if (z && m()) {
            r6p.a("TLayer", "parseLinkLayerPacket: data " + im8.a(bArrC));
            bArrC = yuh.g().c(bArrC, this.t.c(), this.t.b(), this.t.a());
            r6p.a("TLayer", "parseLinkLayerPacket: decrypt " + im8.a(bArrC));
        }
        kz0 kz0Var2 = new kz0(bArrC);
        kz0Var2.h(z);
        return kz0Var2;
    }

    public final void o() {
        l();
        Handler handler = this.o;
        if (handler != null) {
            this.r = true;
            handler.removeCallbacks(this.p);
            this.o.postDelayed(this.p, 15000L);
        }
    }

    public final void p() {
        this.q = false;
        Handler handler = this.o;
        if (handler != null && this.r) {
            handler.removeCallbacks(this.p);
        }
        this.r = false;
    }

    public synchronized void q(int i) {
        r6p.d("TLayer", "setDeviceMaxFrameSize: mDeviceMaxFrameSize change old " + this.k + " ,new " + i);
        this.k = i;
        f(i * 2);
    }

    public void r(jx6 jx6Var) {
        this.t = jx6Var;
        r6p.a("TLayer", "setEncryptConfig: " + this.t);
    }

    public void s(int i) {
        r6p.a("TLayer", "setMTU: mtu change old " + this.i + " ,new " + i);
        this.i = i;
    }

    public void setOnPackedListener(b bVar) {
        this.n = bVar;
    }

    public void t(int i) {
        this.j = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final synchronized void u(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.s == null) {
            r6p.a("TLayer", "spliceMTUPackage: buffer == null");
            return;
        }
        if (z != 0) {
            r6p.k("TLayer", "spliceMTUPackage: buffer =" + this.s.f() + " fromTimeout true");
        }
        int iF = this.s.f();
        byte[] bArrB = this.s.b();
        while (true) {
            boolean z2 = false;
            for (int i4 = z; i4 < iF; i4++) {
                if (bArrB[i4] == -86) {
                    if (i4 + 6 <= iF) {
                        i = i4 + 1;
                        byte b2 = bArrB[i];
                        int i5 = b2 & 127;
                        if ((b2 & ByteCompanionObject.MIN_VALUE) > 0) {
                            i3 = i4 + 2;
                            byte b3 = bArrB[i3];
                            if ((b3 & ByteCompanionObject.MIN_VALUE) > 0) {
                                r6p.k("TLayer", "spliceMTUPackage length overflow to 3bytes");
                            } else {
                                i2 = b3 & 127;
                            }
                        } else {
                            i2 = 0;
                            i3 = i;
                        }
                        int i6 = i5 | (i2 << 7);
                        if (this.k <= 512 || i6 <= this.k) {
                            int i7 = i3 + i6;
                            int i8 = i7 + 2;
                            if (i8 < iF) {
                                int i9 = i7 + 1;
                                int i10 = bArrB[i9] & 255;
                                int i11 = bArrB[i8] & 255;
                                int i12 = ((i11 << 8) | i10) & 65535;
                                int i13 = (i11 | (i10 << 8)) & 65535;
                                int iA = ei2.a(bArrB, i4, i9);
                                if (i12 != iA && i13 != iA) {
                                    r6p.k("TLayer", "spliceMTUPackage crc check error frameStartPosition=" + i4 + " rCrc=" + i12 + " lCrc=" + iA);
                                }
                                p();
                                int i14 = i3 + i6 + 2 + 1;
                                k(bArrB, i4, i14);
                                z = i14;
                            } else {
                                if (!this.q) {
                                    this.s.d();
                                    this.s.a(bArrB, i4, iF - i4);
                                    o();
                                    return;
                                }
                                this.q = false;
                                r6p.k("TLayer", "spliceMTUPackage out of time2, require len=" + i8 + " rcvLen=" + iF);
                            }
                        } else {
                            r6p.k("TLayer", "spliceMTUPackage length overflow " + i6 + " maxLen=" + this.k);
                        }
                    } else {
                        if (!this.q) {
                            this.s.d();
                            this.s.a(bArrB, i4, iF - i4);
                            o();
                            return;
                        }
                        i = i4 + 1;
                        this.q = false;
                        r6p.k("TLayer", "spliceMTUPackage out of time1, require len=" + (i4 + 7) + " rcvLen=" + iF);
                    }
                    z = i;
                } else {
                    if (!z2) {
                        r6p.k("TLayer", "spliceMTUPackage SOF check error " + i4);
                        z2 = true;
                    }
                }
            }
            this.s.d();
            return;
        }
    }

    public synchronized void v(byte[] bArr) {
        try {
            if (this.s == null) {
                this.s = new z42(this.k * 2);
            }
            if (bArr != null && bArr.length != 0) {
                int length = bArr.length;
                f(bArr.length * 2);
                int i = 0;
                while (length > 0) {
                    int iC = this.s.c() - this.s.f();
                    if (length <= iC) {
                        iC = length;
                    }
                    this.s.a(bArr, i, iC);
                    u(false);
                    i += iC;
                    length -= iC;
                }
                return;
            }
            r6p.a("TLayer", "spliceMTUPackage: dataContent == null");
        } catch (Throwable th) {
            throw th;
        }
    }

    public List<byte[]> w(kz0 kz0Var) {
        return j(kz0Var);
    }

    public List<byte[]> x(byte[] bArr) {
        int i = this.i;
        int length = bArr.length;
        ArrayList arrayList = new ArrayList();
        if (length <= i) {
            arrayList.add(bArr);
            return arrayList;
        }
        int i2 = length % i > 0 ? (length / i) + 1 : length / i;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i3 * i;
            arrayList.add(Arrays.copyOfRange(bArr, i4, (i3 == i2 + (-1) ? length - (i * i3) : i) + i4));
            i3++;
        }
        return arrayList;
    }
}
