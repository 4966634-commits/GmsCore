package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.hp9;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class qg1<V extends hp9> {
    public WeakReference<V> a;
    public kq3 b;

    public void e(ocd ocdVar, hc6 hc6Var) {
        if (this.b == null) {
            this.b = new kq3();
        }
        this.b.a(hc6Var);
        ocdVar.D0(mqh.d()).G(new qr() { // from class: com.oplus.aiunit.vision.kg1
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.l();
            }
        }).z(new qr() { // from class: com.oplus.aiunit.vision.mg1
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.m();
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.og1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.n(obj);
            }
        }).h0(oc0.b()).subscribe(hc6Var);
    }

    public void f(V v) {
        this.a = new WeakReference<>(v);
    }

    public void g() {
        WeakReference<V> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
            this.a = null;
        }
        o();
    }

    public Context h() {
        Object objI = i();
        if (objI == null) {
            return null;
        }
        return (Context) objI;
    }

    public V i() {
        WeakReference<V> weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public abstract void j(Intent intent);

    public abstract void k(Bundle bundle);

    public final /* synthetic */ void l() throws Throwable {
        if (i() != null) {
            this.a.get().l();
        }
    }

    public final /* synthetic */ void m() throws Throwable {
        if (i() != null) {
            this.a.get().h();
        }
    }

    public final /* synthetic */ void n(Object obj) throws Throwable {
        if (i() != null) {
            this.a.get().h();
        }
    }

    public void o() {
        kq3 kq3Var = this.b;
        if (kq3Var != null) {
            kq3Var.dispose();
        }
    }
}
