package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class b7r {
    public static final SimpleDateFormat a;
    public static final SimpleDateFormat b;

    @GuardedBy("sharedStringBuilder")
    public static final StringBuilder c;

    static {
        Locale locale = Locale.ROOT;
        a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        b = new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        c = new StringBuilder(33);
    }

    public static String a(long j) {
        String string;
        StringBuilder sb = c;
        synchronized (sb) {
            sb.setLength(0);
            b(j, sb);
            string = sb.toString();
        }
        return string;
    }

    public static void b(long j, StringBuilder sb) {
        if (j == 0) {
            sb.append("0s");
            return;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z = false;
        if (j < 0) {
            sb.append("-");
            if (j != Long.MIN_VALUE) {
                j = -j;
            } else {
                j = Long.MAX_VALUE;
                z = true;
            }
        }
        if (j >= 86400000) {
            sb.append(j / 86400000);
            sb.append("d");
            j %= 86400000;
        }
        if (true == z) {
            j = 25975808;
        }
        if (j >= 3600000) {
            sb.append(j / 3600000);
            sb.append(CmcdData.STREAMING_FORMAT_HLS);
            j %= 3600000;
        }
        if (j >= 60000) {
            sb.append(j / 60000);
            sb.append(CmcdData.OBJECT_TYPE_MANIFEST);
            j %= 60000;
        }
        if (j >= 1000) {
            sb.append(j / 1000);
            sb.append(CmcdData.STREAMING_FORMAT_SS);
            j %= 1000;
        }
        if (j > 0) {
            sb.append(j);
            sb.append("ms");
        }
    }
}
