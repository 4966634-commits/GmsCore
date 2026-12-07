package org.brotli.dec;

import com.oplus.aiunit.vision.bo9;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes12.dex */
public final class d {
    public byte[] A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public byte[] H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public byte[] Z;
    public int b;
    public byte[] d;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int w;
    public int x;
    public int y;
    public byte[] z;
    public int a = 0;
    public final a c = new a();
    public final int[] e = new int[3240];
    public final int[] f = new int[3240];
    public final bo9 k = new bo9();
    public final bo9 l = new bo9();
    public final bo9 m = new bo9();
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int v = 0;
    public int Q = 0;
    public long R = 0;
    public byte[] S = new byte[0];
    public int T = 0;

    public static void a(d dVar) throws IOException {
        int i = dVar.a;
        if (i == 0) {
            throw new IllegalStateException("State MUST be initialized");
        }
        if (i == 11) {
            return;
        }
        dVar.a = 11;
        a.b(dVar.c);
    }

    public static int b(a aVar) {
        if (a.i(aVar, 1) == 0) {
            return 16;
        }
        int i = a.i(aVar, 3);
        if (i != 0) {
            return i + 17;
        }
        int i2 = a.i(aVar, 3);
        if (i2 != 0) {
            return i2 + 8;
        }
        return 17;
    }

    public static void c(d dVar, InputStream inputStream) throws IOException {
        if (dVar.a != 0) {
            throw new IllegalStateException("State MUST be uninitialized");
        }
        a.e(dVar.c, inputStream);
        int iB = b(dVar.c);
        if (iB == 9) {
            throw new BrotliRuntimeException("Invalid 'windowBits' code");
        }
        int i = 1 << iB;
        dVar.P = i;
        dVar.O = i - 16;
        dVar.a = 1;
    }
}
