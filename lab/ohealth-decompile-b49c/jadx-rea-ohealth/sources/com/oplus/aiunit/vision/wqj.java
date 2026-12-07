package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.heytap.health.sleep.formula.formula.jni.OsaAlgorithm;
import com.heytap.health.sleep.formula.formula.result.SnoreFrgDbBean;
import com.heytap.health.sleep.formula.result.SnoreFrgDbBeanV2;
import com.heytap.health.sleep.snore.viewmodel.SnoreViewModel;

/* loaded from: classes11.dex */
public class wqj {
    public final String a = "SnoreTypicalFrgAlgorithm";
    public io.reactivex.rxjava3.disposables.a c = null;
    public final SnoreViewModel b = new SnoreViewModel();

    public static /* synthetic */ void f(short[] sArr, int i, add addVar) {
        addVar.onNext(OsaAlgorithm.getSnoreDb(sArr, i));
        addVar.onComplete();
    }

    public final void h() {
        io.reactivex.rxjava3.disposables.a aVar = this.c;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.c.dispose();
        this.c = null;
    }

    public final /* synthetic */ boolean i(SnoreFrgDbBean snoreFrgDbBean) throws Throwable {
        if (snoreFrgDbBean.snoreDbCurve != null && r0.length > 0.0f) {
            return true;
        }
        f2b.g("SnoreTypicalFrgAlgorithm", "The result of the typical segment detail algorithm is null");
        return false;
    }

    public final /* synthetic */ udd j(long j, SnoreFrgDbBean snoreFrgDbBean) throws Throwable {
        f2b.c("SnoreTypicalFrgAlgorithm", "Typical segment details algorithm results:" + snoreFrgDbBean.snoreDbLen[0] + "/" + snoreFrgDbBean.snoreDbCurve[0]);
        return ocd.d0(new SnoreFrgDbBeanV2(snoreFrgDbBean, j));
    }

    public final /* synthetic */ boolean k(wh4 wh4Var, SnoreFrgDbBeanV2 snoreFrgDbBeanV2) throws Throwable {
        if (!snoreFrgDbBeanV2.isEmpty()) {
            return true;
        }
        f2b.o("SnoreTypicalFrgAlgorithm", "No data, no execution");
        wh4Var.c(false);
        ocd.d0(wh4Var);
        return false;
    }

    public final /* synthetic */ udd l(SnoreFrgDbBeanV2 snoreFrgDbBeanV2) throws Throwable {
        f2b.c("SnoreTypicalFrgAlgorithm", "Save to data db");
        return this.b.t(snoreFrgDbBeanV2.getSnoreDbBuffList());
    }

    public final /* synthetic */ wh4 m(wh4 wh4Var, Boolean bool) throws Throwable {
        f2b.c("SnoreTypicalFrgAlgorithm", "Save to data db result:" + bool);
        wh4Var.c(bool.booleanValue());
        return wh4Var;
    }

    public final /* synthetic */ wh4 n(wh4 wh4Var, Throwable th) throws Throwable {
        f2b.g("SnoreTypicalFrgAlgorithm", "throwable:" + th.getMessage());
        wh4Var.c(false);
        return wh4Var;
    }

    @SuppressLint({"CheckResult"})
    public ocd<wh4> o(@NonNull final wh4 wh4Var) throws Throwable {
        final short[] sArrB = cp7.b(wh4Var.a());
        if (sArrB == null || sArrB.length <= 0) {
            f2b.c("SnoreTypicalFrgAlgorithm", "cutAudio data is null");
            wh4Var.c(false);
            return ocd.d0(wh4Var);
        }
        final int length = sArrB.length;
        final long jM = wh4Var.a().m();
        f2b.o("SnoreTypicalFrgAlgorithm", "startCalculateTypicalFrg :" + sArrB.length + " length=" + length + " firstDataTime=" + jM);
        if (jM > 0) {
            h();
            return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.pqj
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    wqj.f(sArrB, length, addVar);
                }
            }).L(new vse() { // from class: com.oplus.aiunit.vision.qqj
                @Override // com.oplus.aiunit.vision.vse
                public final boolean test(Object obj) {
                    return this.i.i((SnoreFrgDbBean) obj);
                }
            }).N(new g98() { // from class: com.oplus.aiunit.vision.rqj
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.j(jM, (SnoreFrgDbBean) obj);
                }
            }).L(new vse() { // from class: com.oplus.aiunit.vision.sqj
                @Override // com.oplus.aiunit.vision.vse
                public final boolean test(Object obj) {
                    return this.i.k(wh4Var, (SnoreFrgDbBeanV2) obj);
                }
            }).N(new g98() { // from class: com.oplus.aiunit.vision.tqj
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.l((SnoreFrgDbBeanV2) obj);
                }
            }).e0(new g98() { // from class: com.oplus.aiunit.vision.uqj
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.m(wh4Var, (Boolean) obj);
                }
            }).n0(new g98() { // from class: com.oplus.aiunit.vision.vqj
                @Override // com.oplus.aiunit.vision.g98
                public final Object apply(Object obj) {
                    return this.i.n(wh4Var, (Throwable) obj);
                }
            });
        }
        f2b.g("SnoreTypicalFrgAlgorithm", "firstDataTime error");
        wh4Var.c(false);
        return ocd.d0(wh4Var);
    }
}
