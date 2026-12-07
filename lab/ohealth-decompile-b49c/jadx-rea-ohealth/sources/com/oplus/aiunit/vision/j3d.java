package com.oplus.aiunit.vision;

import java.io.File;

/* loaded from: classes2.dex */
public class j3d {
    public String a;
    public String b;

    public String a() {
        return b() + File.separator + this.b;
    }

    public String b() {
        return this.a;
    }

    public j3d c(String str) {
        this.b = str;
        return this;
    }

    public j3d d(String str) {
        this.a = str;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return this;
    }
}
