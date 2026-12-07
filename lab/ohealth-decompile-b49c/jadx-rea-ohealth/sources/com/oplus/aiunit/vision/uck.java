package com.oplus.aiunit.vision;

import android.util.SparseArray;

/* loaded from: classes8.dex */
public class uck {
    public static final SparseArray<vw9> a = new SparseArray<>();

    public static synchronized vw9 a(int i, Class<? extends tck> cls) {
        SparseArray<vw9> sparseArray;
        try {
            try {
                sparseArray = a;
                if (sparseArray.get(i) == null) {
                    sparseArray.put(i, cls.newInstance());
                }
            } catch (Exception e) {
                wm4.b("SportHealthStatFactory", e.getMessage());
                return null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return sparseArray.get(i);
    }

    public static synchronized vw9 b(int i) {
        try {
            if (i == 1001) {
                return a(i, p6k.class);
            }
            if (i == 1002) {
                return a(i, b8k.class);
            }
            if (i == 1004) {
                return a(i, fid.class);
            }
            if (i == 1005) {
                return a(i, wid.class);
            }
            if (i == 1008) {
                return a(i, n89.class);
            }
            if (i == 1009) {
                return a(i, i99.class);
            }
            if (i == 1011) {
                return a(i, bfj.class);
            }
            if (i == 1036) {
                return a(i, gu1.class);
            }
            if (i == 1037) {
                return a(i, wu1.class);
            }
            if (i == 1038) {
                return a(i, a19.class);
            }
            if (i == 1039) {
                return a(i, m19.class);
            }
            if (i == 1071) {
                return a(i, p5l.class);
            }
            if (i == 1078) {
                return a(i, q67.class);
            }
            if (i == 1079) {
                return a(i, i47.class);
            }
            if (i == 1080) {
                return a(i, s5l.class);
            }
            if (i == 1081) {
                return a(i, iwl.class);
            }
            if (i == 1014) {
                return a(i, ns1.class);
            }
            if (i == 1015) {
                return a(i, ft1.class);
            }
            if (i == 1017) {
                return a(i, vnl.class);
            }
            if (i == 1018) {
                return a(i, wol.class);
            }
            if (i == 1024) {
                return a(i, usg.class);
            }
            if (i == 1025) {
                return a(i, vsg.class);
            }
            if (i == 1063) {
                return a(i, u5l.class);
            }
            if (i == 1064) {
                return a(i, pzp.class);
            }
            if (i == 1073) {
                return a(i, n5l.class);
            }
            if (i == 1074) {
                return a(i, mme.class);
            }
            switch (i) {
                case 1058:
                    return a(i, w4l.class);
                case 1059:
                    return a(i, fw1.class);
                case 1060:
                    return a(i, x4l.class);
                default:
                    throw new IllegalArgumentException("Stat class does not exist!");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
