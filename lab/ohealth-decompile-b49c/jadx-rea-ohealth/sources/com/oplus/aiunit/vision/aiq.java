package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class aiq extends qiq {
    public com.google.android.gms.internal.measurement.g0 g;
    public final /* synthetic */ vws h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aiq(vws vwsVar, String str, int i, com.google.android.gms.internal.measurement.g0 g0Var) {
        super(str, i);
        this.h = vwsVar;
        this.g = g0Var;
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final int a() {
        return this.g.l();
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final boolean i() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.qiq
    public final boolean j() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k(Long l, Long l2, com.google.android.gms.internal.measurement.f1 f1Var, boolean z) {
        Object[] objArr = yns.a() && this.h.b().A(this.a, cuq.i0);
        boolean zK = this.g.K();
        boolean zL = this.g.L();
        boolean zM = this.g.M();
        Object[] objArr2 = zK || zL || zM;
        Boolean boolD = null;
        boolD = null;
        boolD = null;
        boolD = null;
        boolD = null;
        if (z && objArr2 != true) {
            this.h.zzj().F().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.b), this.g.N() ? Integer.valueOf(this.g.l()) : null);
            return true;
        }
        com.google.android.gms.internal.measurement.f0 f0VarG = this.g.G();
        boolean zL2 = f0VarG.L();
        if (f1Var.c0()) {
            if (f0VarG.N()) {
                boolD = qiq.d(qiq.c(f1Var.S(), f0VarG.I()), zL2);
            } else {
                this.h.zzj().G().b("No number filter for long property. property", this.h.d().g(f1Var.X()));
            }
        } else if (f1Var.a0()) {
            if (f0VarG.N()) {
                boolD = qiq.d(qiq.b(f1Var.E(), f0VarG.I()), zL2);
            } else {
                this.h.zzj().G().b("No number filter for double property. property", this.h.d().g(f1Var.X()));
            }
        } else if (!f1Var.e0()) {
            this.h.zzj().G().b("User property has no value, property", this.h.d().g(f1Var.X()));
        } else if (f0VarG.P()) {
            boolD = qiq.d(qiq.g(f1Var.Z(), f0VarG.J(), this.h.zzj()), zL2);
        } else if (!f0VarG.N()) {
            this.h.zzj().G().b("No string or number filter defined. property", this.h.d().g(f1Var.X()));
        } else if (com.google.android.gms.measurement.internal.o.b0(f1Var.Z())) {
            boolD = qiq.d(qiq.e(f1Var.Z(), f0VarG.I()), zL2);
        } else {
            this.h.zzj().G().c("Invalid user property value for Numeric number filter. property, value", this.h.d().g(f1Var.X()), f1Var.Z());
        }
        this.h.zzj().F().b("Property filter result", boolD == null ? AbstractJsonLexerKt.NULL : boolD);
        if (boolD == null) {
            return false;
        }
        this.c = Boolean.TRUE;
        if (zM && !boolD.booleanValue()) {
            return true;
        }
        if (!z || this.g.K()) {
            this.d = boolD;
        }
        if (boolD.booleanValue() && objArr2 != false && f1Var.d0()) {
            long jU = f1Var.U();
            if (l != null) {
                jU = l.longValue();
            }
            if (objArr != false && this.g.K() && !this.g.L() && l2 != null) {
                jU = l2.longValue();
            }
            if (this.g.L()) {
                this.f = Long.valueOf(jU);
            } else {
                this.e = Long.valueOf(jU);
            }
        }
        return true;
    }
}
