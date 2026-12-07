package com.oplus.aiunit.vision;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class l93 {
    public static final l93 e = new a().b();
    public final dgn a;
    public final List<o1b> b;
    public final uf8 c;
    public final String d;

    public static final class a {
        public dgn a = null;
        public List<o1b> b = new ArrayList();
        public uf8 c = null;
        public String d = "";

        public a a(o1b o1bVar) {
            this.b.add(o1bVar);
            return this;
        }

        public l93 b() {
            return new l93(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a c(String str) {
            this.d = str;
            return this;
        }

        public a d(uf8 uf8Var) {
            this.c = uf8Var;
            return this;
        }

        public a e(dgn dgnVar) {
            this.a = dgnVar;
            return this;
        }
    }

    public l93(dgn dgnVar, List<o1b> list, uf8 uf8Var, String str) {
        this.a = dgnVar;
        this.b = list;
        this.c = uf8Var;
        this.d = str;
    }

    public static a e() {
        return new a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.d;
    }

    @Protobuf(tag = 3)
    public uf8 b() {
        return this.c;
    }

    @Protobuf(tag = 2)
    public List<o1b> c() {
        return this.b;
    }

    @Protobuf(tag = 1)
    public dgn d() {
        return this.a;
    }

    public byte[] f() {
        return s1f.a(this);
    }
}
