package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_common.zziv;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public final class sis implements lhs {
    public final g1s a;
    public qbs b = new qbs();

    public sis(g1s g1sVar, int i) {
        this.a = g1sVar;
        fks.a();
    }

    public static lhs d(g1s g1sVar) {
        return new sis(g1sVar, 0);
    }

    @Override // com.oplus.aiunit.vision.lhs
    public final byte[] a(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.e(this.b.m());
        try {
            fks.a();
            if (i == 0) {
                return new ria().j(ftr.a).k(true).i().encode(this.a.f()).getBytes("utf-8");
            }
            n1s n1sVarF = this.a.f();
            lnq lnqVar = new lnq();
            ftr.a.a(lnqVar);
            return lnqVar.b().a(n1sVarF);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // com.oplus.aiunit.vision.lhs
    public final lhs b(zziv zzivVar) {
        this.a.c(zzivVar);
        return this;
    }

    @Override // com.oplus.aiunit.vision.lhs
    public final lhs c(qbs qbsVar) {
        this.b = qbsVar;
        return this;
    }

    @Override // com.oplus.aiunit.vision.lhs
    public final String zzc() {
        rcs rcsVarC = this.a.f().c();
        return (rcsVarC == null || jlr.b(rcsVarC.k())) ? "NA" : (String) ise.l(rcsVarC.k());
    }
}
