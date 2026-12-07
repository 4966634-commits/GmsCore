package com.oplus.aiunit.vision;

import android.util.ArrayMap;
import android.util.SparseIntArray;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;

/* loaded from: classes8.dex */
public class yxe {
    public static final SparseIntArray a;
    public static final SparseIntArray b;
    public static final ArrayMap<String, Integer> c;
    public static final SparseIntArray d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        a = sparseIntArray;
        sparseIntArray.put(6, 10);
        sparseIntArray.put(1, 20);
        sparseIntArray.put(41, 20);
        sparseIntArray.put(19, 10);
        sparseIntArray.put(8, 30);
        sparseIntArray.put(9, 40);
        sparseIntArray.put(12, 40);
        sparseIntArray.put(2, 40);
        sparseIntArray.put(40, 40);
        sparseIntArray.put(22, 40);
        sparseIntArray.put(127, 30);
        sparseIntArray.put(10, 30);
        sparseIntArray.put(13, 40);
        sparseIntArray.put(14, 30);
        sparseIntArray.put(15, 40);
        sparseIntArray.put(16, 30);
        sparseIntArray.put(17, 40);
        sparseIntArray.put(18, 30);
        sparseIntArray.put(3, 50);
        sparseIntArray.put(34, 40);
        sparseIntArray.put(5, 60);
        sparseIntArray.put(7, 70);
        sparseIntArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE, 70);
        sparseIntArray.put(43, 30);
        sparseIntArray.put(44, 40);
        sparseIntArray.put(ScreenMirrorSportProto.OPPO_SPORT_TYPE.PLAYGROUND_RUN_VALUE, 40);
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        b = sparseIntArray2;
        sparseIntArray2.put(-10, 10);
        sparseIntArray2.put(0, 20);
        sparseIntArray2.put(1, 30);
        sparseIntArray2.put(-1, 40);
        ArrayMap<String, Integer> arrayMap = new ArrayMap<>();
        c = arrayMap;
        arrayMap.put("mobile", 10);
        arrayMap.put("Phone", 10);
        arrayMap.put("Watch", 30);
        arrayMap.put("Band", 30);
        arrayMap.put("WATCH2", 30);
        arrayMap.put("WATCH_GT", 30);
        arrayMap.put("BAND2", 30);
        arrayMap.put("REALME_GT", 30);
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        d = sparseIntArray3;
        sparseIntArray3.put(5, 10);
        sparseIntArray3.put(4, 20);
        sparseIntArray3.put(3, 30);
        sparseIntArray3.put(2, 50);
    }

    public static int a(int i, int i2) {
        SparseIntArray sparseIntArray = d;
        return Integer.valueOf(sparseIntArray.get(i)).compareTo(Integer.valueOf(sparseIntArray.get(i2)));
    }

    public static Integer b(String str) {
        if (l80.a(str)) {
            return c.get("Phone");
        }
        ArrayMap<String, Integer> arrayMap = c;
        Integer num = arrayMap.get(str);
        return num != null ? num : arrayMap.get("Band");
    }

    public static int c(int i) {
        return a.get(i);
    }
}
