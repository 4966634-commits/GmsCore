package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import androidx.camera.video.AudioStats;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class rsh {

    public static class a implements Comparator<b> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar2.b, bVar.b);
        }
    }

    public static class b {
        public final dp8 a;
        public final double b;

        public b(dp8 dp8Var, double d) {
            this.a = dp8Var;
            this.b = d;
        }
    }

    public static List<Integer> a(Map<Integer, Integer> map) {
        return b(map, 4, -12417548, true);
    }

    public static List<Integer> b(Map<Integer, Integer> map, int i, int i2, boolean z) {
        ArrayList<dp8> arrayList = new ArrayList();
        int[] iArr = new int[LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE];
        double d = AudioStats.AUDIO_AMPLITUDE_NONE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            dp8 dp8VarB = dp8.b(entry.getKey().intValue());
            arrayList.add(dp8VarB);
            int iFloor = (int) Math.floor(dp8VarB.d());
            int iIntValue = entry.getValue().intValue();
            iArr[iFloor] = iArr[iFloor] + iIntValue;
            d += iIntValue;
        }
        double[] dArr = new double[LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE];
        for (int i3 = 0; i3 < 360; i3++) {
            double d2 = iArr[i3] / d;
            for (int i4 = i3 - 14; i4 < i3 + 16; i4++) {
                int iG = pib.g(i4);
                dArr[iG] = dArr[iG] + d2;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (dp8 dp8Var : arrayList) {
            double d3 = dArr[pib.g((int) Math.round(dp8Var.d()))];
            if (!z || (dp8Var.c() >= 5.0d && d3 > 0.01d)) {
                arrayList2.add(new b(dp8Var, (d3 * 100.0d * 0.7d) + ((dp8Var.c() - 48.0d) * (dp8Var.c() < 48.0d ? 0.1d : 0.3d))));
            }
        }
        Collections.sort(arrayList2, new a());
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 90; i5 >= 15; i5--) {
            arrayList3.clear();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                dp8 dp8Var2 = ((b) it.next()).a;
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList3.add(dp8Var2);
                        break;
                    }
                    if (pib.c(dp8Var2.d(), ((dp8) it2.next()).d()) < i5) {
                        break;
                    }
                }
                if (arrayList3.size() >= i) {
                    break;
                }
            }
            if (arrayList3.size() >= i) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty()) {
            arrayList4.add(Integer.valueOf(i2));
            return arrayList4;
        }
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Integer.valueOf(((dp8) it3.next()).h()));
        }
        return arrayList4;
    }
}
