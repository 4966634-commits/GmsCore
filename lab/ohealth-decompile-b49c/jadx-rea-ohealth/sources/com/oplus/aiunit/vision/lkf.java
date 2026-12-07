package com.oplus.aiunit.vision;

import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class lkf extends l8 {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, FitnessProto$FitnessCmdId.CMD_RELAX_DATA_BIG_CORE_DETAIL_VALUE, 91}, new int[]{62, FitnessProto$FitnessCmdId.CMD_MCU_SPO2_ALL_DAY_MONITOR_VALUE, TsExtractor.TS_STREAM_TYPE_DTS_HD, FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE, 169, 85, 44, 132}, new int[]{185, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, Opcodes.IFLE, 52, 156}, new int[]{46, TsExtractor.TS_STREAM_TYPE_DTS, 203, 187, 139, 206, FitnessProto$FitnessCmdId.CMD_MCU_BUTTON_TO_PAUSE_OR_RESUME_VALUE, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, new int[]{70, 210, 208, 202, 184, 130, FitnessProto$FitnessCmdId.CMD_MCU_FALL_DOWN_VALUE, 115}, new int[]{134, FitnessProto$FitnessCmdId.CMD_MCU_AUTO_PAUSE_SPORT_VALUE, 151, 31, 93, 68, 204, FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE}, new int[]{Opcodes.LCMP, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, Opcodes.IFNE, 40}, new int[]{120, Opcodes.FCMPL, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 182, 124}, new int[]{161, 61, 183, 127, FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE, 88, 53, Opcodes.IF_ICMPEQ}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, Opcodes.IF_ICMPNE, 58, FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List<w87> g = new ArrayList(11);
    public final List<x87> h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static boolean A(fr7 fr7Var, boolean z, boolean z2) {
        return (fr7Var.c() == 0 && z && z2) ? false : true;
    }

    public static boolean B(Iterable<w87> iterable, Iterable<x87> iterable2) {
        for (x87 x87Var : iterable2) {
            for (w87 w87Var : iterable) {
                Iterator<w87> it = x87Var.a().iterator();
                while (it.hasNext()) {
                    if (w87Var.equals(it.next())) {
                        break;
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean C(List<w87> list, boolean z) {
        for (int[] iArr : p) {
            int size = list.size();
            int length = iArr.length;
            if (z) {
                if (size == length) {
                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).a().c() != iArr[i]) {
                            break;
                        }
                    }
                    return true;
                }
                continue;
            } else if (size > length) {
                continue;
            }
        }
        return false;
    }

    public static boolean D(List<w87> list, int i) {
        if (list.isEmpty()) {
            return true;
        }
        for (int[] iArr : p) {
            if (list.size() + 1 <= iArr.length) {
                for (int size = list.size(); size < iArr.length; size++) {
                    if (iArr[size] == i) {
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            if (iArr[(size - i2) - 1] != list.get((list.size() - i2) - 1).a().c()) {
                                break;
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void F(Collection<w87> collection, Collection<x87> collection2) {
        Iterator<x87> it = collection2.iterator();
        while (it.hasNext()) {
            x87 next = it.next();
            if (next.a().size() != collection.size()) {
                Iterator<w87> it2 = next.a().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        it.remove();
                        break;
                    } else if (!collection.contains(it2.next())) {
                        break;
                    }
                }
            }
        }
    }

    public static void H(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public static m2h v(List<w87> list) throws NotFoundException, FormatException {
        String strD = w7.a(vl1.a(list)).d();
        v2h[] v2hVarArrA = list.get(0).a().a();
        v2h[] v2hVarArrA2 = list.get(list.size() - 1).a().a();
        m2h m2hVar = new m2h(strD, null, new v2h[]{v2hVarArrA[0], v2hVarArrA[1], v2hVarArrA2[0], v2hVarArrA2[1]}, BarcodeFormat.RSS_EXPANDED);
        m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]e0");
        return m2hVar;
    }

    public static int z(ul1 ul1Var, int i) {
        return ul1Var.g(i) ? ul1Var.j(ul1Var.k(i)) : ul1Var.k(ul1Var.j(i));
    }

    public final fr7 E(ul1 ul1Var, int i, boolean z, List<w87> list) {
        int iK;
        int i2;
        int i3;
        if (z) {
            int i4 = this.i[0] - 1;
            while (i4 >= 0 && !ul1Var.g(i4)) {
                i4--;
            }
            int i5 = i4 + 1;
            int[] iArr = this.i;
            i3 = iArr[0] - i5;
            iK = iArr[1];
            i2 = i5;
        } else {
            int[] iArr2 = this.i;
            int i6 = iArr2[0];
            iK = ul1Var.k(iArr2[1] + 1);
            i2 = i6;
            i3 = iK - this.i[1];
        }
        int i7 = iK;
        int[] iArrJ = j();
        System.arraycopy(iArrJ, 0, iArrJ, 1, iArrJ.length - 1);
        iArrJ[0] = i3;
        try {
            int iQ = l8.q(iArrJ, n);
            if (!D(list, iQ)) {
                return null;
            }
            if (!list.isEmpty()) {
                w87 w87Var = list.get(list.size() - 1);
                int i8 = w87Var.a().b()[0];
                float f = ((r9 - i8) / 15.0f) * 17.0f;
                float f2 = w87Var.a().b()[1];
                float f3 = f * 2.0f;
                float f4 = (0.9f * f3) + f2;
                float f5 = f2 + (f3 * 1.1f);
                float f6 = i2;
                if (f6 < f4 || f6 > f5) {
                    return null;
                }
            }
            return new fr7(iQ, new int[]{i2, i7}, i2, i7, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public w87 G(ul1 ul1Var, List<w87> list, int i) throws NotFoundException {
        fr7 fr7VarE;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        bw4 bw4VarW = null;
        int iZ = -1;
        boolean z2 = true;
        bw4 bw4VarW2 = null;
        do {
            y(ul1Var, list, iZ);
            fr7VarE = E(ul1Var, i, z, list);
            if (fr7VarE == null) {
                iZ = z(ul1Var, this.i[0]);
            } else {
                try {
                    bw4VarW2 = w(ul1Var, fr7VarE, z, true);
                    z2 = false;
                } catch (NotFoundException unused) {
                    iZ = z(ul1Var, this.i[0]);
                }
            }
        } while (z2);
        if (!list.isEmpty() && list.get(list.size() - 1).d()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            bw4VarW = w(ul1Var, fr7VarE, z, false);
        } catch (NotFoundException unused2) {
        }
        return new w87(bw4VarW2, bw4VarW, fr7VarE);
    }

    public final void I(int i) {
        boolean zC = false;
        int i2 = 0;
        boolean zC2 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                break;
            }
            x87 x87Var = this.h.get(i2);
            if (x87Var.b() > i) {
                zC = x87Var.c(this.g);
                break;
            } else {
                zC2 = x87Var.c(this.g);
                i2++;
            }
        }
        if (zC || zC2 || B(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new x87(this.g, i));
        F(this.g, this.h);
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        this.j = false;
        try {
            return v(x(i, ul1Var));
        } catch (NotFoundException unused) {
            this.j = true;
            return v(this.x(i, ul1Var));
        }
    }

    public final void r(int i) throws NotFoundException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iD = nib.d(m());
        int iD2 = nib.d(k());
        boolean z5 = true;
        if (iD > 13) {
            z2 = true;
            z = false;
        } else if (iD < 4) {
            z = true;
            z2 = false;
        } else {
            z = false;
            z2 = false;
        }
        if (iD2 > 13) {
            z4 = true;
            z3 = false;
        } else if (iD2 < 4) {
            z3 = true;
            z4 = false;
        } else {
            z3 = false;
            z4 = false;
        }
        int i2 = (iD + iD2) - i;
        boolean z6 = (iD & 1) == 1;
        boolean z7 = (iD2 & 1) == 0;
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (z6) {
                    if (z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z2 = true;
                } else {
                    if (!z7) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    z4 = true;
                }
            } else if (z6) {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (iD < iD2) {
                    z4 = true;
                } else {
                    z3 = true;
                    z2 = true;
                }
            } else if (z7) {
                throw NotFoundException.getNotFoundInstance();
            }
            z5 = z;
        } else if (z6) {
            if (z7) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else {
            if (!z7) {
                throw NotFoundException.getNotFoundInstance();
            }
            z3 = true;
            z5 = z;
        }
        if (z5) {
            if (z2) {
                throw NotFoundException.getNotFoundInstance();
            }
            l8.o(m(), n());
        }
        if (z2) {
            l8.h(m(), n());
        }
        if (z3) {
            if (z4) {
                throw NotFoundException.getNotFoundInstance();
            }
            l8.o(k(), n());
        }
        if (z4) {
            l8.h(k(), l());
        }
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final boolean s() {
        w87 w87Var = this.g.get(0);
        bw4 bw4VarB = w87Var.b();
        bw4 bw4VarC = w87Var.c();
        if (bw4VarC == null) {
            return false;
        }
        int iA = bw4VarC.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            w87 w87Var2 = this.g.get(i2);
            iA += w87Var2.b().a();
            int i3 = i + 1;
            bw4 bw4VarC2 = w87Var2.c();
            if (bw4VarC2 != null) {
                iA += bw4VarC2.a();
                i += 2;
            } else {
                i = i3;
            }
        }
        return ((i + (-4)) * 211) + (iA % 211) == bw4VarB.b();
    }

    public final List<w87> t(List<x87> list, int i) throws NotFoundException {
        while (i < this.h.size()) {
            x87 x87Var = this.h.get(i);
            this.g.clear();
            Iterator<x87> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(x87Var.a());
            if (C(this.g, false)) {
                if (this.s()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.add(x87Var);
                try {
                    return this.t(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final List<w87> u(boolean z) {
        List<w87> listT = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            listT = t(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return listT;
    }

    public bw4 w(ul1 ul1Var, fr7 fr7Var, boolean z, boolean z2) throws NotFoundException {
        int[] iArrI = i();
        Arrays.fill(iArrI, 0);
        if (z2) {
            zgd.g(ul1Var, fr7Var.b()[0], iArrI);
        } else {
            zgd.f(ul1Var, fr7Var.b()[1], iArrI);
            int i = 0;
            for (int length = iArrI.length - 1; i < length; length--) {
                int i2 = iArrI[i];
                iArrI[i] = iArrI[length];
                iArrI[length] = i2;
                i++;
            }
        }
        float fD = nib.d(iArrI) / 17;
        float f = (fr7Var.b()[1] - fr7Var.b()[0]) / 15.0f;
        if (Math.abs(fD - f) / f > 0.3f) {
            throw NotFoundException.getNotFoundInstance();
        }
        int[] iArrM = m();
        int[] iArrK = k();
        float[] fArrN = n();
        float[] fArrL = l();
        for (int i3 = 0; i3 < iArrI.length; i3++) {
            float f2 = (iArrI[i3] * 1.0f) / fD;
            int i4 = (int) (0.5f + f2);
            if (i4 < 1) {
                if (f2 < 0.3f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 1;
            } else if (i4 > 8) {
                if (f2 > 8.7f) {
                    throw NotFoundException.getNotFoundInstance();
                }
                i4 = 8;
            }
            int i5 = i3 / 2;
            if ((i3 & 1) == 0) {
                iArrM[i5] = i4;
                fArrN[i5] = f2 - i4;
            } else {
                iArrK[i5] = i4;
                fArrL[i5] = f2 - i4;
            }
        }
        r(17);
        int iC = (((fr7Var.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
        int i6 = 0;
        int i7 = 0;
        for (int length2 = iArrM.length - 1; length2 >= 0; length2--) {
            if (A(fr7Var, z, z2)) {
                i6 += iArrM[length2] * o[iC][length2 * 2];
            }
            i7 += iArrM[length2];
        }
        int i8 = 0;
        for (int length3 = iArrK.length - 1; length3 >= 0; length3--) {
            if (A(fr7Var, z, z2)) {
                i8 += iArrK[length3] * o[iC][(length3 * 2) + 1];
            }
        }
        int i9 = i6 + i8;
        if ((i7 & 1) != 0 || i7 > 13 || i7 < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i10 = (13 - i7) / 2;
        int i11 = k[i10];
        return new bw4((mkf.b(iArrM, i11, true) * l[i10]) + mkf.b(iArrK, 9 - i11, false) + m[i10], i9);
    }

    public List<w87> x(int i, ul1 ul1Var) throws NotFoundException {
        this.g.clear();
        boolean z = false;
        while (!z) {
            try {
                List<w87> list = this.g;
                list.add(G(ul1Var, list, i));
            } catch (NotFoundException e) {
                if (this.g.isEmpty()) {
                    throw e;
                }
                z = true;
            }
        }
        if (s() && C(this.g, true)) {
            return this.g;
        }
        boolean zIsEmpty = this.h.isEmpty();
        I(i);
        if (!zIsEmpty) {
            List<w87> listU = u(false);
            if (listU != null) {
                return listU;
            }
            List<w87> listU2 = u(true);
            if (listU2 != null) {
                return listU2;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void y(ul1 ul1Var, List<w87> list, int i) throws NotFoundException {
        int[] iArrJ = j();
        iArrJ[0] = 0;
        iArrJ[1] = 0;
        iArrJ[2] = 0;
        iArrJ[3] = 0;
        int iL = ul1Var.l();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).a().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (true) {
            if (i >= iL) {
                break;
            }
            boolean zG = ul1Var.g(i);
            boolean z3 = !zG;
            if (zG) {
                z2 = z3;
                break;
            } else {
                i++;
                z2 = z3;
            }
        }
        int i2 = 0;
        boolean z4 = z2;
        int i3 = i;
        while (i < iL) {
            if (ul1Var.g(i) != z4) {
                iArrJ[i2] = iArrJ[i2] + 1;
            } else {
                if (i2 == 3) {
                    if (z) {
                        H(iArrJ);
                    }
                    if (l8.p(iArrJ)) {
                        int[] iArr = this.i;
                        iArr[0] = i3;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        H(iArrJ);
                    }
                    i3 += iArrJ[0] + iArrJ[1];
                    iArrJ[0] = iArrJ[2];
                    iArrJ[1] = iArrJ[3];
                    iArrJ[2] = 0;
                    iArrJ[3] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArrJ[i2] = 1;
                z4 = !z4;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
