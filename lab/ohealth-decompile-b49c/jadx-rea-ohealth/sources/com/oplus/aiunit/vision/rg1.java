package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.ip9;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class rg1<V extends ip9> {
    public WeakReference<V> i;
    public kq3 j;

    public void f(ocd ocdVar, hc6 hc6Var) {
        if (this.j == null) {
            this.j = new kq3();
        }
        this.j.a(hc6Var);
        ocdVar.D0(mqh.d()).G(new qr() { // from class: com.oplus.aiunit.vision.lg1
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.m();
            }
        }).z(new qr() { // from class: com.oplus.aiunit.vision.ng1
            @Override // com.oplus.aiunit.vision.qr
            public final void run() throws Throwable {
                this.a.n();
            }
        }).C(new a04() { // from class: com.oplus.aiunit.vision.pg1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.o(obj);
            }
        }).h0(oc0.b()).subscribe(hc6Var);
    }

    public void g(V v) {
        this.i = new WeakReference<>(v);
    }

    public void h() {
        WeakReference<V> weakReference = this.i;
        if (weakReference != null) {
            weakReference.clear();
            this.i = null;
        }
        p();
    }

    public Context i() {
        Object objJ = j();
        if (objJ == null) {
            return null;
        }
        return (Context) objJ;
    }

    public V j() {
        WeakReference<V> weakReference = this.i;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public abstract void k(Intent intent);

    public abstract void l(Bundle bundle);

    public final /* synthetic */ void m() throws Throwable {
        if (j() != null) {
            this.i.get().l();
        }
    }

    public final /* synthetic */ void n() throws Throwable {
        if (j() != null) {
            this.i.get().h();
        }
    }

    public final /* synthetic */ void o(Object obj) throws Throwable {
        if (j() != null) {
            this.i.get().h();
        }
    }

    public void p() {
        kq3 kq3Var = this.j;
        if (kq3Var != null) {
            kq3Var.dispose();
        }
    }
}
