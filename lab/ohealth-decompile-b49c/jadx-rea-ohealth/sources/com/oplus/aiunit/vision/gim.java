package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public class gim implements z93 {
    public static gim a;

    public static gim a() {
        if (a == null) {
            a = new gim();
        }
        return a;
    }

    @Override // com.oplus.aiunit.vision.z93
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
