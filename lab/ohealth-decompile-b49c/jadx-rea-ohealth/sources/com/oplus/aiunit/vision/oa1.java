package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class oa1<T, R> extends ia1<R> {
    public int u = 0;
    public int v = 0;

    @Override // com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        this.v = X();
        P();
    }

    @Override // com.oplus.aiunit.vision.ia1
    public void P() {
        hnp.a("BaseInstallItemPresenter", "loadData pageNo " + this.u);
        final boolean z = this.u == 0;
        sq9 sq9VarG = this.q.g();
        int i = this.u;
        int i2 = this.v;
        b0(sq9VarG, i * i2, i2).b(new a04() { // from class: com.oplus.aiunit.vision.la1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Y(z, obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ma1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Z((Throwable) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ia1
    public void S() {
    }

    public abstract f2h<R> W(T t);

    public int X() {
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void Y(boolean z, Object obj) throws Throwable {
        f2h<R> f2hVarW;
        hnp.a("BaseInstallItemPresenter", "loadData " + obj);
        if (obj == 0 || (f2hVarW = W(obj)) == null) {
            a0(z, true, null);
        } else {
            a0(z, f2hVarW.b(), f2hVarW.a());
        }
        this.u++;
    }

    public final /* synthetic */ void Z(Throwable th) throws Throwable {
        if (j() != 0) {
            ((ja1) j()).w2();
        }
        hnp.g("BaseInstallItemPresenter", "loadData exception " + th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a0(final boolean z, final boolean z2, final List<R> list) {
        final ja1 ja1Var = (ja1) j();
        if (ja1Var != 0) {
            ((Activity) ja1Var).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.na1
                @Override // java.lang.Runnable
                public final void run() {
                    ja1Var.u1(z, z2, list);
                }
            });
        }
    }

    public abstract ocd<T> b0(sq9 sq9Var, int i, int i2);

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.rg1
    public void l(Bundle bundle) {
        if (wrc.e()) {
            super.l(bundle);
        } else {
            hnp.g("BaseInstallItemPresenter", "[initData] --> not network and sync failed. ");
            ((ja1) j()).b3();
        }
    }
}
