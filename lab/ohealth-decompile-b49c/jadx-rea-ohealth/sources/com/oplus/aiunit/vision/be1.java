package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.nio.charset.StandardCharsets;

/* loaded from: classes2.dex */
public abstract class be1 implements mw9 {
    public k1b a;
    public qm6 b;
    public ks c;
    public int d = 1;
    public int e = 1;

    public interface a {
        void a(String str);
    }

    public be1() {
    }

    public static /* synthetic */ void b(be1 be1Var, byte b, String str, boolean z, String str2) {
        be1Var.getClass();
        be1Var.a.m(new r0b(b, str, str2, z));
    }

    public abstract void c(String str, String str2, boolean z, byte b);

    public final String d(String str) {
        return str;
    }

    @Override // com.oplus.aiunit.vision.mw9
    public void e(String str, String str2) {
        n(5, str, str2, false);
        if (this.a == null) {
            c(str, str2, this.e != 6, (byte) 5);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 5, strD, str2, false);
        }
    }

    public void f(String str, String str2, boolean z) {
        n(5, str, str2, z);
        if (this.a == null) {
            c(str, str2, z, (byte) 5);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 5, strD, str2, z);
        }
    }

    public int g() {
        return 101;
    }

    public void h(String str, String str2) {
        n(3, str, str2, false);
        if (this.a == null) {
            c(str, str2, this.e != 6, (byte) 3);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 3, strD, str2, false);
        }
    }

    public void i(String str, String str2, boolean z) {
        n(3, str, str2, z);
        if (this.a == null) {
            c(str, str2, z, (byte) 3);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 3, strD, str2, z);
        }
    }

    public final void j(int i, String str, String str2) {
        if (i == 1) {
            Log.v(str, str2);
            return;
        }
        if (i == 2) {
            Log.d(str, str2);
            return;
        }
        if (i == 3) {
            Log.i(str, str2);
        } else if (i == 4) {
            Log.w(str, str2);
        } else {
            if (i != 5) {
                return;
            }
            Log.e(str, str2);
        }
    }

    public final void k(final byte b, final String str, String str2, final boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.length() > 25600) {
            str2 = str2.substring(0, 25600) + "...";
        }
        o(str2, new a() { // from class: com.oplus.aiunit.vision.ae1
            @Override // com.oplus.aiunit.vision.be1.a
            public final void a(String str3) {
                be1.b(this.a, b, str, z, str3);
            }
        });
    }

    public void l(int i) {
        this.e = i;
    }

    public void m(int i) {
        this.d = i;
    }

    public final void n(final int i, final String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        qm6 qm6Var = this.b;
        boolean zO = qm6Var == null ? true : qm6Var.o(i);
        if (z || zO) {
            if (str2.length() > 25600) {
                str2 = str2.substring(0, 25600) + "...";
            }
            o(str2, new a() { // from class: com.oplus.aiunit.vision.zd1
                @Override // com.oplus.aiunit.vision.be1.a
                public final void a(String str3) {
                    this.a.j(i, str, str3);
                }
            });
        }
    }

    public final void o(String str, a aVar) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        int length = bytes.length;
        if (length <= 3980) {
            aVar.a(str);
            return;
        }
        int iCeil = (int) Math.ceil(length / 3980);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            i2++;
            int iMin = Math.min(i + 3980, length);
            while (iMin < length && (bytes[iMin] & 192) == 128) {
                iMin--;
            }
            int i3 = iMin - i;
            byte[] bArr = new byte[i3];
            System.arraycopy(bytes, i, bArr, 0, i3);
            aVar.a(new String(bArr, StandardCharsets.UTF_8) + String.format("[%d/%d] ", Integer.valueOf(i2), Integer.valueOf(iCeil)));
            i = iMin;
        }
    }

    public void p(String str, String str2) {
        n(1, str, str2, false);
        if (this.a == null) {
            c(str, str2, this.e != 6, (byte) 1);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 1, strD, str2, false);
        }
    }

    public void q(String str, String str2, boolean z) {
        n(1, str, str2, z);
        if (this.a == null) {
            c(str, str2, z, (byte) 1);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 1, strD, str2, z);
        }
    }

    public void r(String str, String str2) {
        n(4, str, str2, false);
        if (this.a == null) {
            c(str, str2, this.e != 6, (byte) 4);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 4, strD, str2, false);
        }
    }

    public void s(String str, String str2, boolean z) {
        n(4, str, str2, z);
        if (this.a == null) {
            c(str, str2, z, (byte) 4);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 4, strD, str2, z);
        }
    }

    @Override // com.oplus.aiunit.vision.mw9
    public void d(String str, String str2) {
        n(2, str, str2, false);
        if (this.a == null) {
            c(str, str2, this.e != 6, (byte) 2);
            return;
        }
        String strD = d(str);
        if (this.a.i()) {
            k((byte) 2, strD, str2, false);
        }
    }

    public be1(k1b k1bVar) {
        this.a = k1bVar;
    }

    public void e(String str, String str2, boolean z) {
        n(2, str, str2, z);
        if (this.a != null) {
            String strD = d(str);
            if (this.a.i()) {
                k((byte) 2, strD, str2, z);
                return;
            }
            return;
        }
        c(str, str2, z, (byte) 2);
    }
}
