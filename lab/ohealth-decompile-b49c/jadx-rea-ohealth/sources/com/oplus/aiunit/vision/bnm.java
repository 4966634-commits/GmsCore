package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class bnm {
    public String a;
    public String b;

    public bnm(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static bnm c(int i) {
        return i == 0 ? new bnm("c", "℃") : new bnm("f", "℉");
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
