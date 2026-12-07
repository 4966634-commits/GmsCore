package com.oplus.aiunit.vision;

import android.os.Environment;
import android.os.StatFs;

/* loaded from: classes11.dex */
public class sfl {
    public static String[] a = {"B", "KB", "MB", "GB", "TB"};

    public static long a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long availableBlocks = statFs.getAvailableBlocks();
        StringBuilder sb = new StringBuilder();
        sb.append("currently available memory：");
        long j = availableBlocks * blockSize;
        sb.append(j);
        f2b.o("storage", sb.toString());
        return j;
    }

    public static boolean b() {
        return a() <= 734003200;
    }
}
