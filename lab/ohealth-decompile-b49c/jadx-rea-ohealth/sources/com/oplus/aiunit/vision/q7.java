package com.oplus.aiunit.vision;

import com.google.common.cache.LongAddables;

/* loaded from: classes4.dex */
public final class q7 implements r7 {
    public final i3b a = LongAddables.a();
    public final i3b b = LongAddables.a();
    public final i3b c = LongAddables.a();
    public final i3b d = LongAddables.a();
    public final i3b e = LongAddables.a();
    public final i3b f = LongAddables.a();

    public static long h(long j) {
        if (j >= 0) {
            return j;
        }
        return Long.MAX_VALUE;
    }

    @Override // com.oplus.aiunit.vision.r7
    public void a(int i) {
        this.a.add(i);
    }

    @Override // com.oplus.aiunit.vision.r7
    public void b() {
        this.f.increment();
    }

    @Override // com.oplus.aiunit.vision.r7
    public void c(long j) {
        this.c.increment();
        this.e.add(j);
    }

    @Override // com.oplus.aiunit.vision.r7
    public void d(int i) {
        this.b.add(i);
    }

    @Override // com.oplus.aiunit.vision.r7
    public void e(long j) {
        this.d.increment();
        this.e.add(j);
    }

    @Override // com.oplus.aiunit.vision.r7
    public pk2 f() {
        return new pk2(h(this.a.sum()), h(this.b.sum()), h(this.c.sum()), h(this.d.sum()), h(this.e.sum()), h(this.f.sum()));
    }

    public void g(r7 r7Var) {
        pk2 pk2VarF = r7Var.f();
        this.a.add(pk2VarF.b());
        this.b.add(pk2VarF.e());
        this.c.add(pk2VarF.d());
        this.d.add(pk2VarF.c());
        this.e.add(pk2VarF.f());
        this.f.add(pk2VarF.a());
    }
}
