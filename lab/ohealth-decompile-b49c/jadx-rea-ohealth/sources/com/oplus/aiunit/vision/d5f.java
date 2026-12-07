package com.oplus.aiunit.vision;

import androidx.annotation.RestrictTo;
import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.QuantizerWu;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes4.dex */
public final class d5f {
    public static Map<Integer, Integer> a(int[] iArr, int i) {
        Set<Integer> setKeySet = new QuantizerWu().i(iArr, i).a.keySet();
        int[] iArr2 = new int[setKeySet.size()];
        Iterator<Integer> it = setKeySet.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            iArr2[i2] = it.next().intValue();
            i2++;
        }
        return g5f.a(iArr, iArr2, i);
    }
}
