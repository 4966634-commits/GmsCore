package com.oplus.aiunit.vision;

/* loaded from: classes8.dex */
public class x9i implements kgd {
    public static String d = "com.oplus.aiunit.vision.x9i";
    public int a = -1;
    public boolean b = true;
    public boolean c = true;

    public x9i(String str) {
        c(str);
    }

    @Override // com.oplus.aiunit.vision.kgd
    public void a(int i) {
    }

    public void b(int i) {
        this.a = i;
    }

    public void c(String str) {
        try {
            b(Integer.valueOf(str).intValue());
        } catch (NumberFormatException unused) {
            f2b.o(d, "shareType transform error!!");
        }
    }
}
