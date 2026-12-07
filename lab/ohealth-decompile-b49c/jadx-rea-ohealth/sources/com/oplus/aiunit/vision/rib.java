package com.oplus.aiunit.vision;

import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public final class rib {
    public static final int[][] a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    public static final int[][] b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    public static final int[][] c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, 126, -1}, new int[]{6, 26, 52, 78, 104, 130, -1}, new int[]{6, 30, 56, 82, 108, 134, -1}, new int[]{6, 34, 60, 86, 112, TsExtractor.TS_STREAM_TYPE_DTS, -1}, new int[]{6, 30, 58, 86, 114, 142, -1}, new int[]{6, 34, 62, 90, 118, 146, -1}, new int[]{6, 30, 54, 78, 102, 126, 150}, new int[]{6, 24, 50, 76, 102, 128, Opcodes.IFNE}, new int[]{6, 28, 54, 80, 106, 132, Opcodes.IFLE}, new int[]{6, 32, 58, 84, 110, TsExtractor.TS_STREAM_TYPE_DTS_HD, 162}, new int[]{6, 26, 54, 82, 110, TsExtractor.TS_STREAM_TYPE_DTS, 166}, new int[]{6, 30, 58, 86, 114, 142, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}};
    public static final int[][] d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    public static void a(ul1 ul1Var, ErrorCorrectionLevel errorCorrectionLevel, tbo tboVar, int i, n52 n52Var) throws WriterException {
        c(n52Var);
        d(tboVar, n52Var);
        l(errorCorrectionLevel, i, n52Var);
        s(tboVar, n52Var);
        f(ul1Var, i, n52Var);
    }

    public static int b(int i, int i2) {
        if (i2 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iN = n(i2);
        int iN2 = i << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i2 << (n(iN2) - iN);
        }
        return iN2;
    }

    public static void c(n52 n52Var) {
        n52Var.a((byte) -1);
    }

    public static void d(tbo tboVar, n52 n52Var) throws WriterException {
        j(n52Var);
        e(n52Var);
        r(tboVar, n52Var);
        k(n52Var);
    }

    public static void e(n52 n52Var) throws WriterException {
        if (n52Var.b(8, n52Var.d() - 8) == 0) {
            throw new WriterException();
        }
        n52Var.f(8, n52Var.d() - 8, 1);
    }

    public static void f(ul1 ul1Var, int i, n52 n52Var) throws WriterException {
        boolean zG;
        int iE = n52Var.e() - 1;
        int iD = n52Var.d() - 1;
        int i2 = 0;
        int i3 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < n52Var.d()) {
                for (int i4 = 0; i4 < 2; i4++) {
                    int i5 = iE - i4;
                    if (o(n52Var.b(i5, iD))) {
                        if (i2 < ul1Var.l()) {
                            zG = ul1Var.g(i2);
                            i2++;
                        } else {
                            zG = false;
                        }
                        if (i != -1 && z9b.f(i, i5, iD)) {
                            zG = !zG;
                        }
                        n52Var.g(i5, iD, zG);
                    }
                }
                iD += i3;
            }
            i3 = -i3;
            iD += i3;
            iE -= 2;
        }
        if (i2 == ul1Var.l()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i2 + '/' + ul1Var.l());
    }

    public static void g(int i, int i2, n52 n52Var) throws WriterException {
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i + i3;
            if (!o(n52Var.b(i4, i2))) {
                throw new WriterException();
            }
            n52Var.f(i4, i2, 0);
        }
    }

    public static void h(int i, int i2, n52 n52Var) {
        for (int i3 = 0; i3 < 5; i3++) {
            int[] iArr = b[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                n52Var.f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void i(int i, int i2, n52 n52Var) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = a[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                n52Var.f(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    public static void j(n52 n52Var) throws WriterException {
        int length = a[0].length;
        i(0, 0, n52Var);
        i(n52Var.e() - length, 0, n52Var);
        i(0, n52Var.e() - length, n52Var);
        g(0, 7, n52Var);
        g(n52Var.e() - 8, 7, n52Var);
        g(0, n52Var.e() - 8, n52Var);
        m(7, 0, n52Var);
        m(n52Var.d() - 8, 0, n52Var);
        m(7, n52Var.d() - 7, n52Var);
    }

    public static void k(n52 n52Var) {
        int i = 8;
        while (i < n52Var.e() - 8) {
            int i2 = i + 1;
            int i3 = i2 % 2;
            if (o(n52Var.b(i, 6))) {
                n52Var.f(i, 6, i3);
            }
            if (o(n52Var.b(6, i))) {
                n52Var.f(6, i, i3);
            }
            i = i2;
        }
    }

    public static void l(ErrorCorrectionLevel errorCorrectionLevel, int i, n52 n52Var) throws WriterException {
        int iD;
        ul1 ul1Var = new ul1();
        p(errorCorrectionLevel, i, ul1Var);
        for (int i2 = 0; i2 < ul1Var.l(); i2++) {
            boolean zG = ul1Var.g((ul1Var.l() - 1) - i2);
            int[] iArr = d[i2];
            n52Var.g(iArr[0], iArr[1], zG);
            int iE = 8;
            if (i2 < 8) {
                iD = 8;
                iE = (n52Var.e() - i2) - 1;
            } else {
                iD = (n52Var.d() - 7) + (i2 - 8);
            }
            n52Var.g(iE, iD, zG);
        }
    }

    public static void m(int i, int i2, n52 n52Var) throws WriterException {
        for (int i3 = 0; i3 < 7; i3++) {
            int i4 = i2 + i3;
            if (!o(n52Var.b(i, i4))) {
                throw new WriterException();
            }
            n52Var.f(i, i4, 0);
        }
    }

    public static int n(int i) {
        return 32 - Integer.numberOfLeadingZeros(i);
    }

    public static boolean o(int i) {
        return i == -1;
    }

    public static void p(ErrorCorrectionLevel errorCorrectionLevel, int i, ul1 ul1Var) throws WriterException {
        if (!t4f.b(i)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i;
        ul1Var.c(bits, 5);
        ul1Var.c(b(bits, 1335), 10);
        ul1 ul1Var2 = new ul1();
        ul1Var2.c(21522, 15);
        ul1Var.t(ul1Var2);
        if (ul1Var.l() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + ul1Var.l());
    }

    public static void q(tbo tboVar, ul1 ul1Var) throws WriterException {
        ul1Var.c(tboVar.j(), 6);
        ul1Var.c(b(tboVar.j(), 7973), 12);
        if (ul1Var.l() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + ul1Var.l());
    }

    public static void r(tbo tboVar, n52 n52Var) {
        if (tboVar.j() < 2) {
            return;
        }
        int[] iArr = c[tboVar.j() - 1];
        for (int i : iArr) {
            if (i >= 0) {
                for (int i2 : iArr) {
                    if (i2 >= 0 && o(n52Var.b(i2, i))) {
                        h(i2 - 2, i - 2, n52Var);
                    }
                }
            }
        }
    }

    public static void s(tbo tboVar, n52 n52Var) throws WriterException {
        if (tboVar.j() < 7) {
            return;
        }
        ul1 ul1Var = new ul1();
        q(tboVar, ul1Var);
        int i = 17;
        for (int i2 = 0; i2 < 6; i2++) {
            for (int i3 = 0; i3 < 3; i3++) {
                boolean zG = ul1Var.g(i);
                i--;
                n52Var.g(i2, (n52Var.d() - 11) + i3, zG);
                n52Var.g((n52Var.d() - 11) + i3, i2, zG);
            }
        }
    }
}
