package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes7.dex */
public class pm6 {
    public Context a;
    public int b;
    public String[] c;

    public pm6(Context context) {
        this.a = context;
        c();
    }

    public int a() {
        return this.b;
    }

    public String[] b() {
        return this.c;
    }

    public final void c() {
        this.b = 18;
        this.c = new String[18];
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.c;
            if (i >= strArr.length) {
                return;
            }
            i2 += 600;
            strArr[i] = yyk.o(i2);
            i++;
        }
    }
}
