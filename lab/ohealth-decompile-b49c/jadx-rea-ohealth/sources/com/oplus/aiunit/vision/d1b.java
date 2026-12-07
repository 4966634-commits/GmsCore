package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.io.File;

/* loaded from: classes4.dex */
public class d1b {
    public static final b c = new b();
    public final vn7 a;
    public an7 b;

    public static final class b implements an7 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.an7
        public byte[] a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.an7
        public void b() {
        }

        @Override // com.oplus.aiunit.vision.an7
        public void c(long j, String str) {
        }

        @Override // com.oplus.aiunit.vision.an7
        public void d() {
        }

        @Override // com.oplus.aiunit.vision.an7
        public String e() {
            return null;
        }
    }

    public d1b(vn7 vn7Var) {
        this.a = vn7Var;
        this.b = c;
    }

    public void a() {
        this.b.b();
    }

    public byte[] b() {
        return this.b.a();
    }

    @Nullable
    public String c() {
        return this.b.e();
    }

    public final File d(String str) {
        return this.a.o(str, "userlog");
    }

    public final void e(String str) {
        this.b.d();
        this.b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    public void f(File file, int i) {
        this.b = new f6f(file, i);
    }

    public void g(long j, String str) {
        this.b.c(j, str);
    }

    public d1b(vn7 vn7Var, String str) {
        this(vn7Var);
        e(str);
    }
}
