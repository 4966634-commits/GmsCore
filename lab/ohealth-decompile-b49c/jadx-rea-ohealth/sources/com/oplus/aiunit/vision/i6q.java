package com.oplus.aiunit.vision;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class i6q implements Comparator {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(File file, File file2) {
        long jP = n5q.p(file.getName());
        long jP2 = n5q.p(file2.getName());
        if (jP != jP2) {
            if (jP < jP2) {
                return 1;
            }
            return jP == jP2 ? 0 : -1;
        }
        int iK = n5q.k(file.getName());
        int iK2 = n5q.k(file2.getName());
        if (iK < iK2) {
            return 1;
        }
        return iK == iK2 ? 0 : -1;
    }
}
