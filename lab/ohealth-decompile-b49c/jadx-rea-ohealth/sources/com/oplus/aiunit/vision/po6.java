package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.EcgProcessHelper;
import com.heytap.health.EcgResult;
import java.util.List;

/* loaded from: classes10.dex */
public class po6 {

    public static class a {
        public int a;
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        @NonNull
        public String toString() {
            return "modeFlag:" + this.a + ", filterFlag:" + this.b + ", processFlag:" + this.c;
        }
    }

    public static a a(int i) {
        boolean zH = hnh.m("ecg_setting_table").h("lowFreqSwitch", false);
        boolean zH2 = hnh.m("ecg_setting_table").h("powerFreq50hz", false);
        boolean zH3 = hnh.m("ecg_setting_table").h("powerFreq60hz", false);
        int iP = hnh.l().p("ecg_measure_type", 0);
        int i2 = zH ? 2 : 1;
        if (iP == 0) {
            i2 = 1;
        }
        if (i > 7500) {
            iP = 2;
        }
        return new a(iP, i2, (zH2 && zH3) ? 0 : (zH2 || !zH3) ? (!zH2 || zH3) ? 3 : 2 : 1);
    }

    public static synchronized void b(List<Entry> list, int i, int i2, float f, int i3) {
        try {
            int size = list.size();
            int[] iArr = new int[size];
            for (int i4 = 0; i4 < size; i4++) {
                iArr[i4] = (int) list.get(i4).getY();
            }
            int[] iArr2 = {i3 + 1};
            a aVarA = a(list.size());
            f2b.c("ECGRecordProcessor", "process status:" + aVarA);
            EcgProcessHelper.offline_QRSDet_process(iArr, new int[size], iArr2, size, i, aVarA.a, aVarA.b, aVarA.c, new EcgResult(i2, 0, 0));
            for (int i5 = 0; i5 < size; i5++) {
                list.get(i5).setY(r3[i5] / f);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
