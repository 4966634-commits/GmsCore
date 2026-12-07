package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class jls extends lks {
    public jls(com.google.android.gms.measurement.internal.n nVar) {
        super(nVar);
    }

    private final String q(String str) {
        String strM = m().M(str);
        if (TextUtils.isEmpty(strM)) {
            return cuq.r.a(null);
        }
        Uri uri = Uri.parse(cuq.r.a(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority(strM + "." + uri.getAuthority());
        return builderBuildUpon.build().toString();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ fkq b() {
        return super.b();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ arq c() {
        return super.c();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ hkr d() {
        return super.d();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ ror e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ lns f() {
        return super.f();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void h() {
        super.h();
    }

    @Override // com.oplus.aiunit.vision.fzr
    public final /* bridge */ /* synthetic */ void i() {
        super.i();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.o j() {
        return super.j();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ vws k() {
        return super.k();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ rnq l() {
        return super.l();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ com.google.android.gms.measurement.internal.d m() {
        return super.m();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ qhs n() {
        return super.n();
    }

    @Override // com.oplus.aiunit.vision.lks
    public final /* bridge */ /* synthetic */ jls o() {
        return super.o();
    }

    public final Pair<rls, Boolean> p(String str) {
        bgr bgrVarC0;
        if (oss.a() && b().o(cuq.v0)) {
            f();
            if (lns.C0(str)) {
                zzj().F().a("sgtm feature flag enabled.");
                bgr bgrVarC02 = l().C0(str);
                if (bgrVarC02 != null) {
                    String strL = bgrVarC02.l();
                    com.google.android.gms.internal.measurement.m0 m0VarG = m().G(str);
                    if (m0VarG != null && (bgrVarC0 = l().C0(str)) != null && ((m0VarG.Z() && m0VarG.O().l() == 100) || f().z0(str, bgrVarC0.u()) || (!TextUtils.isEmpty(strL) && strL.hashCode() % 100 < m0VarG.O().l()))) {
                        rls rlsVar = null;
                        if (bgrVarC02.B()) {
                            zzj().F().a("sgtm upload enabled in manifest.");
                            com.google.android.gms.internal.measurement.m0 m0VarG2 = m().G(bgrVarC02.k());
                            if (m0VarG2 != null && m0VarG2.Z()) {
                                String strH = m0VarG2.O().H();
                                if (!TextUtils.isEmpty(strH)) {
                                    String strG = m0VarG2.O().G();
                                    zzj().F().c("sgtm configured with upload_url, server_info", strH, TextUtils.isEmpty(strG) ? "Y" : "N");
                                    if (TextUtils.isEmpty(strG)) {
                                        rlsVar = new rls(strH);
                                    } else {
                                        HashMap map = new HashMap();
                                        map.put("x-sgtm-server-info", strG);
                                        if (!TextUtils.isEmpty(bgrVarC02.u())) {
                                            map.put("x-gtm-server-preview", bgrVarC02.u());
                                        }
                                        rlsVar = new rls(strH, map);
                                    }
                                }
                            }
                        }
                        if (rlsVar != null) {
                            return Pair.create(rlsVar, Boolean.FALSE);
                        }
                    }
                }
                return Pair.create(new rls(q(str)), Boolean.TRUE);
            }
        }
        return Pair.create(new rls(q(str)), Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ y93 zzb() {
        return super.zzb();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ bkq zzd() {
        return super.zzd();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ nkr zzj() {
        return super.zzj();
    }

    @Override // com.oplus.aiunit.vision.fzr, com.oplus.aiunit.vision.ozr
    public final /* bridge */ /* synthetic */ ntr zzl() {
        return super.zzl();
    }
}
