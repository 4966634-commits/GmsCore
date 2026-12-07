package com.oplus.aiunit.vision;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes7.dex */
public final class y5q implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        boolean zR = n5q.r(file.getName());
        return !zR ? file.getName().indexOf("LSBLE-") == 0 : zR;
    }
}
