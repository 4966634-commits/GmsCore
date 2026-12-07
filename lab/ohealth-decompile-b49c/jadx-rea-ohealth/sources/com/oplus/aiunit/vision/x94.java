package com.oplus.aiunit.vision;

import java.io.File;
import java.io.IOException;

/* loaded from: classes4.dex */
public class x94 {
    public final String a;
    public final vn7 b;

    public x94(String str, vn7 vn7Var) {
        this.a = str;
        this.b = vn7Var;
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e) {
            m2b.f().e("Error creating marker: " + this.a, e);
            return false;
        }
    }

    public final File b() {
        return this.b.e(this.a);
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
