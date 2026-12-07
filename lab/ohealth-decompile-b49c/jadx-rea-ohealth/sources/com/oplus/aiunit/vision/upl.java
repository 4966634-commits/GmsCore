package com.oplus.aiunit.vision;

import com.google.protobuf.ByteString;

/* loaded from: classes2.dex */
public class upl {
    public static String a(String str) {
        return str;
    }

    public static String b(ByteString byteString) {
        if (byteString == null) {
            return "";
        }
        try {
            return byteString.toStringUtf8();
        } catch (Exception e) {
            hnp.g("StringUtil", "byteToString convert exception " + e);
            return "";
        }
    }

    public static String c(long j) {
        return String.format("%.1fMB", Float.valueOf(j / 1048576.0f));
    }

    public static String d(int i, long j) {
        float f = j;
        return String.format("%.1fMB/%.1fMB", Float.valueOf((i * f) / 1.048576E8f), Float.valueOf(f / 1048576.0f));
    }
}
