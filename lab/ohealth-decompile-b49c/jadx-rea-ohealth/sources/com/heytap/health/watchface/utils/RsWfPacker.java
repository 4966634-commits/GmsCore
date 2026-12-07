package com.heytap.health.watchface.utils;

import com.oplus.aiunit.vision.hnp;

/* loaded from: classes2.dex */
public class RsWfPacker {

    public static class a {
        public static final RsWfPacker a = new RsWfPacker();
    }

    static {
        System.loadLibrary("rs_watchface_packer");
    }

    public static RsWfPacker b() {
        return a.a;
    }

    public int a(String str, String str2) {
        hnp.a("RsWfPacker", "fileDir " + str + " outPath " + str2);
        return pack(str, str2, str, "AI");
    }

    public native int pack(String str, String str2, String str3, String str4);

    public RsWfPacker() {
    }
}
