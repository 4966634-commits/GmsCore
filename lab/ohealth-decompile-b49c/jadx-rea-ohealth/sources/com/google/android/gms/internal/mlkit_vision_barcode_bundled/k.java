package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.frr;
import com.oplus.aiunit.vision.j7r;
import com.oplus.aiunit.vision.pdr;
import com.oplus.aiunit.vision.s7r;
import com.oplus.aiunit.vision.t3r;
import com.oplus.aiunit.vision.xir;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public abstract class k extends t3r {
    public static final Logger b = Logger.getLogger(k.class.getName());
    public static final boolean c = frr.C();
    public s7r a;

    public k() {
        throw null;
    }

    public static int A(xir xirVar) {
        int iZzF = xirVar.zzF();
        return a(iZzF) + iZzF;
    }

    public static int B(xir xirVar, dnr dnrVar) {
        int iD = ((h) xirVar).d(dnrVar);
        return a(iD) + iD;
    }

    public static int C(String str) {
        int length;
        try {
            length = z.e(str);
        } catch (zzhd unused) {
            length = str.getBytes(pdr.a).length;
        }
        return a(length) + length;
    }

    public static int a(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int b(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    @Deprecated
    public static int z(int i, xir xirVar, dnr dnrVar) {
        int iA = a(i << 3);
        return iA + iA + ((h) xirVar).d(dnrVar);
    }

    public final void c() {
        if (f() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void d(String str, zzhd zzhdVar) throws IOException {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhdVar);
        byte[] bytes = str.getBytes(pdr.a);
        try {
            int length = bytes.length;
            w(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(e);
        }
    }

    public abstract int f();

    public abstract void g(byte b2) throws IOException;

    public abstract void h(int i, boolean z) throws IOException;

    public abstract void i(int i, zzdf zzdfVar) throws IOException;

    public abstract void j(int i, int i2) throws IOException;

    public abstract void k(int i) throws IOException;

    public abstract void l(int i, long j) throws IOException;

    public abstract void m(long j) throws IOException;

    public abstract void n(int i, int i2) throws IOException;

    public abstract void o(int i) throws IOException;

    public abstract void p(byte[] bArr, int i, int i2) throws IOException;

    public abstract void q(int i, xir xirVar, dnr dnrVar) throws IOException;

    public abstract void r(int i, xir xirVar) throws IOException;

    public abstract void s(int i, zzdf zzdfVar) throws IOException;

    public abstract void t(int i, String str) throws IOException;

    public abstract void u(int i, int i2) throws IOException;

    public abstract void v(int i, int i2) throws IOException;

    public abstract void w(int i) throws IOException;

    public abstract void x(int i, long j) throws IOException;

    public abstract void y(long j) throws IOException;

    public /* synthetic */ k(j7r j7rVar) {
    }
}
