package com.oplus.aiunit.vision;

import androidx.media3.extractor.ts.TsExtractor;
import com.google.zxing.FormatException;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;

/* loaded from: classes9.dex */
public final class sbo {
    public static final sbo[] h = a();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final c f;
    public final int g;

    public static final class b {
        public final int a;
        public final int b;

        public int a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public sbo(int i, int i2, int i3, int i4, int i5, c cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = cVar;
        int iB = cVar.b();
        int iA = 0;
        for (b bVar : cVar.a()) {
            iA += bVar.a() * (bVar.b() + iB);
        }
        this.g = iA;
    }

    public static sbo[] a() {
        int i = 1;
        int i2 = 5;
        sbo sboVar = new sbo(1, 10, 10, 8, 8, new c(i2, new b(i, 3)));
        sbo sboVar2 = new sbo(2, 12, 12, 10, 10, new c(7, new b(i, i2)));
        sbo sboVar3 = new sbo(3, 14, 14, 12, 12, new c(10, new b(i, 8)));
        int i3 = 12;
        sbo sboVar4 = new sbo(4, 16, 16, 14, 14, new c(i3, new b(i, i3)));
        int i4 = 18;
        sbo sboVar5 = new sbo(5, 18, 18, 16, 16, new c(14, new b(i, i4)));
        sbo sboVar6 = new sbo(6, 20, 20, 18, 18, new c(i4, new b(i, 22)));
        sbo sboVar7 = new sbo(7, 22, 22, 20, 20, new c(20, new b(i, 30)));
        int i5 = 36;
        sbo sboVar8 = new sbo(8, 24, 24, 22, 22, new c(24, new b(i, i5)));
        sbo sboVar9 = new sbo(9, 26, 26, 24, 24, new c(28, new b(i, 44)));
        sbo sboVar10 = new sbo(10, 32, 32, 14, 14, new c(i5, new b(i, 62)));
        int i6 = 42;
        sbo sboVar11 = new sbo(11, 36, 36, 16, 16, new c(i6, new b(i, 86)));
        sbo sboVar12 = new sbo(12, 40, 40, 18, 18, new c(48, new b(i, 114)));
        int i7 = 56;
        sbo sboVar13 = new sbo(13, 44, 44, 20, 20, new c(i7, new b(i, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE)));
        int i8 = 68;
        sbo sboVar14 = new sbo(14, 48, 48, 22, 22, new c(i8, new b(i, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE)));
        int i9 = 2;
        sbo sboVar15 = new sbo(15, 52, 52, 24, 24, new c(i6, new b(i9, 102)));
        sbo sboVar16 = new sbo(16, 64, 64, 14, 14, new c(i7, new b(i9, 140)));
        int i10 = 4;
        sbo sboVar17 = new sbo(17, 72, 72, 16, 16, new c(i5, new b(i10, 92)));
        sbo sboVar18 = new sbo(18, 80, 80, 18, 18, new c(48, new b(i10, 114)));
        sbo sboVar19 = new sbo(19, 88, 88, 20, 20, new c(i7, new b(i10, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE)));
        sbo sboVar20 = new sbo(20, 96, 96, 22, 22, new c(i8, new b(i10, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE)));
        int i11 = 6;
        sbo sboVar21 = new sbo(21, 104, 104, 24, 24, new c(i7, new b(i11, TsExtractor.TS_STREAM_TYPE_DTS_HD)));
        sbo sboVar22 = new sbo(22, 120, 120, 18, 18, new c(i8, new b(i11, 175)));
        sbo sboVar23 = new sbo(23, 132, 132, 20, 20, new c(62, new b(8, 163)));
        sbo sboVar24 = new sbo(24, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, 22, 22, new c(62, new b(8, 156), new b(i9, 155)));
        int i12 = 1;
        sbo sboVar25 = new sbo(25, 8, 18, 6, 16, new c(7, new b(i12, 5)));
        sbo sboVar26 = new sbo(26, 8, 32, 6, 14, new c(11, new b(i12, 10)));
        int i13 = 1;
        sbo sboVar27 = new sbo(27, 12, 26, 10, 24, new c(14, new b(i13, 16)));
        sbo sboVar28 = new sbo(28, 12, 36, 10, 16, new c(18, new b(i13, 22)));
        int i14 = 32;
        sbo sboVar29 = new sbo(29, 16, 36, 14, 16, new c(24, new b(1, i14)));
        int i15 = 1;
        sbo sboVar30 = new sbo(30, 16, 48, 14, 22, new c(28, new b(i15, 49)));
        sbo sboVar31 = new sbo(31, 8, 48, 6, 22, new c(15, new b(i15, 18)));
        int i16 = 1;
        sbo sboVar32 = new sbo(32, 8, 64, 6, 14, new c(18, new b(i16, 24)));
        sbo sboVar33 = new sbo(33, 8, 80, 6, 18, new c(22, new b(i16, i14)));
        int i17 = 38;
        int i18 = 1;
        return new sbo[]{sboVar, sboVar2, sboVar3, sboVar4, sboVar5, sboVar6, sboVar7, sboVar8, sboVar9, sboVar10, sboVar11, sboVar12, sboVar13, sboVar14, sboVar15, sboVar16, sboVar17, sboVar18, sboVar19, sboVar20, sboVar21, sboVar22, sboVar23, sboVar24, sboVar25, sboVar26, sboVar27, sboVar28, sboVar29, sboVar30, sboVar31, sboVar32, sboVar33, new sbo(34, 8, 96, 6, 22, new c(28, new b(1, i17))), new sbo(35, 8, 120, 6, 18, new c(i14, new b(1, 49))), new sbo(36, 8, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, 6, 22, new c(i5, new b(1, 63))), new sbo(37, 12, 64, 10, 14, new c(27, new b(1, 43))), new sbo(38, 12, 88, 10, 20, new c(i5, new b(i18, 64))), new sbo(39, 16, 64, 14, 14, new c(i5, new b(i18, 62))), new sbo(40, 20, 36, 18, 16, new c(28, new b(i18, 44))), new sbo(41, 20, 44, 18, 20, new c(34, new b(i18, i7))), new sbo(42, 20, 64, 18, 14, new c(42, new b(1, 84))), new sbo(43, 22, 48, 20, 22, new c(i17, new b(1, 72))), new sbo(44, 24, 48, 22, 22, new c(41, new b(1, 80))), new sbo(45, 24, 64, 22, 14, new c(46, new b(1, 108))), new sbo(46, 26, 40, 24, 18, new c(i17, new b(1, 70))), new sbo(47, 26, 48, 24, 22, new c(42, new b(1, 90))), new sbo(48, 26, 64, 24, 14, new c(50, new b(1, 118)))};
    }

    public static sbo h(int i, int i2) throws FormatException {
        if ((i & 1) != 0 || (i2 & 1) != 0) {
            throw FormatException.getFormatInstance();
        }
        for (sbo sboVar : h) {
            if (sboVar.b == i && sboVar.c == i2) {
                return sboVar;
            }
        }
        throw FormatException.getFormatInstance();
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.d;
    }

    public c d() {
        return this.f;
    }

    public int e() {
        return this.c;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.g;
    }

    public int i() {
        return this.a;
    }

    public String toString() {
        return String.valueOf(this.a);
    }

    public static final class c {
        public final int a;
        public final b[] b;

        public b[] a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public c(int i, b bVar) {
            this.a = i;
            this.b = new b[]{bVar};
        }

        public c(int i, b bVar, b bVar2) {
            this.a = i;
            this.b = new b[]{bVar, bVar2};
        }
    }
}
