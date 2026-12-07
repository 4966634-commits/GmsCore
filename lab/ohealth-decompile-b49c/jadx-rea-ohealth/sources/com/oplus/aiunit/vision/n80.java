package com.oplus.aiunit.vision;

import android.util.SparseArray;
import com.heytap.databaseengineservice.store.dataalgprocess.HrOnlineLearningProcess;

/* loaded from: classes8.dex */
public class n80 {
    public static final SparseArray<uo9> a = new SparseArray<>();

    public static synchronized uo9 a(int i, Class<? extends mv8> cls) {
        SparseArray<uo9> sparseArray;
        try {
            try {
                sparseArray = a;
                if (sparseArray.get(i) == null) {
                    sparseArray.put(i, cls.getDeclaredConstructor(null).newInstance(null));
                }
            } catch (Exception e) {
                wm4.b("AlgProcessDataFactory", "getOrDefault, e=" + e.getMessage());
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sparseArray.get(i);
    }

    public static synchronized uo9 b(int i) {
        if (i == 1) {
            return a(i, qri.class);
        }
        if (i != 3) {
            throw new IllegalArgumentException("alg process class does not exist!");
        }
        return a(i, HrOnlineLearningProcess.class);
    }
}
