package com.oplus.aiunit.vision;

import java.text.DecimalFormat;

/* loaded from: classes11.dex */
public class lk2 {
    public static final String a = "lk2";

    public static String a(long j) {
        String str;
        DecimalFormat decimalFormat = new DecimalFormat("#.0");
        if (j == 0) {
            return "0B";
        }
        if (j < 1024) {
            str = decimalFormat.format(j) + "B";
        } else if (j < 1048576) {
            str = decimalFormat.format(j / 1024.0d) + "K";
        } else if (j < 1073741824) {
            str = decimalFormat.format(j / 1048576.0d) + "M";
        } else {
            str = decimalFormat.format(j / 1.073741824E9d) + "G";
        }
        f2b.c(a, "fileSizeString = " + str);
        return str;
    }
}
