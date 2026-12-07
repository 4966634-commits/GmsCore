package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class k3q extends i9q {
    public static q8q p(byte[] bArr, q8q q8qVar) {
        if (bArr != null && bArr.length > 0) {
            try {
                int iC = o3q.c(bArr[0]);
                int iC2 = o3q.c(bArr[1]);
                if (iC2 == 1) {
                    q8qVar = new q8q();
                    q8qVar.h(Integer.toHexString(iC));
                    q8qVar.g(iC2);
                    q8qVar.m(1);
                    int iC3 = o3q.c(bArr[2]);
                    int i = iC3 > bArr.length ? 17 : iC3;
                    q8qVar.b(iC3);
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 3, bArr2, 0, i);
                    q8qVar.e(bArr2);
                    q8qVar.c(Integer.toHexString(o3q.c(bArr2[0])));
                } else if (q8qVar != null && q8qVar.v() != null) {
                    q8qVar.m(q8qVar.t() + 1);
                    int length = bArr.length - 2;
                    int length2 = q8qVar.v().length + length;
                    if (length2 > q8qVar.i()) {
                        length = q8qVar.i() - q8qVar.v().length;
                        length2 = q8qVar.i();
                    }
                    byte[] bArr3 = new byte[length2];
                    System.arraycopy(q8qVar.v(), 0, bArr3, 0, q8qVar.v().length);
                    System.arraycopy(bArr, 2, bArr3, q8qVar.v().length, length);
                    q8qVar.e(bArr3);
                }
                if (q(q8qVar)) {
                    return q8qVar;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static boolean q(q8q q8qVar) {
        return q8qVar != null && q8qVar.v() != null && q8qVar.v().length > 0 && q8qVar.v().length == q8qVar.i();
    }
}
