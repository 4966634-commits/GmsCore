package com.google.android.gms.internal.measurement;

import com.oplus.aiunit.vision.bis;
import com.oplus.aiunit.vision.kks;
import com.oplus.aiunit.vision.rhs;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class y1 extends rhs<bis, bis> {
    public static void m(Object obj, bis bisVar) {
        ((u1) obj).zzb = bisVar;
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ int a(bis bisVar) {
        return bisVar.a();
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ bis b(bis bisVar, bis bisVar2) {
        bis bisVar3 = bisVar;
        bis bisVar4 = bisVar2;
        return bis.k().equals(bisVar4) ? bisVar3 : bis.k().equals(bisVar3) ? bis.c(bisVar3, bisVar4) : bisVar3.b(bisVar4);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void c(bis bisVar, int i, zzhx zzhxVar) {
        bisVar.e((i << 3) | 2, zzhxVar);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void d(bis bisVar, kks kksVar) throws IOException {
        bisVar.g(kksVar);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ int e(bis bisVar) {
        return bisVar.i();
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void f(bis bisVar, int i, long j) {
        bisVar.e(i << 3, Long.valueOf(j));
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void g(bis bisVar, kks kksVar) throws IOException {
        bisVar.j(kksVar);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void h(Object obj, bis bisVar) {
        m(obj, bisVar);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ bis i(Object obj) {
        bis bisVar = ((u1) obj).zzb;
        if (bisVar != bis.k()) {
            return bisVar;
        }
        bis bisVarL = bis.l();
        m(obj, bisVarL);
        return bisVarL;
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ void j(Object obj, bis bisVar) {
        m(obj, bisVar);
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final /* synthetic */ bis k(Object obj) {
        return ((u1) obj).zzb;
    }

    @Override // com.oplus.aiunit.vision.rhs
    public final void l(Object obj) {
        ((u1) obj).zzb.m();
    }
}
