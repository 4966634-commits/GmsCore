package com.oplus.aiunit.vision;

/* loaded from: classes11.dex */
public final class thk {
    public static String a(int i, boolean z) {
        int i2 = i / 10;
        if (z) {
            if (i2 < 35) {
                return "35\"";
            }
            if (i2 > 540) {
                return "9'00\"";
            }
        } else {
            if (i2 < 40) {
                return "40\"";
            }
            if (i2 > 600) {
                return "10'00\"";
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i2 / 60);
        sb.append("'");
        int i3 = i2 % 60;
        if (i3 >= 10) {
            sb.append(i3);
            sb.append("\"");
        } else {
            sb.append("0");
            sb.append(i3);
            sb.append("\"");
        }
        return sb.toString();
    }
}
