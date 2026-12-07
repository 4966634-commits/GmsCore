package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public final class v4t implements h4t {
    public final uvs a;
    public p2t b = new p2t();
    public final int c;

    public v4t(uvs uvsVar, int i) {
        this.a = uvsVar;
        u5t.a();
        this.c = i;
    }

    public static h4t d(uvs uvsVar) {
        return new v4t(uvsVar, 0);
    }

    public static h4t e(uvs uvsVar, int i) {
        return new v4t(uvsVar, 1);
    }

    @Override // com.oplus.aiunit.vision.h4t
    public final byte[] a(int i, boolean z) {
        this.b.f(Boolean.valueOf(1 == (i ^ 1)));
        this.b.e(Boolean.FALSE);
        this.a.i(this.b.m());
        try {
            u5t.a();
            if (i == 0) {
                return new ria().j(oqs.a).k(true).i().encode(this.a.j()).getBytes("utf-8");
            }
            wvs wvsVarJ = this.a.j();
            hir hirVar = new hir();
            oqs.a.a(hirVar);
            return hirVar.b().a(wvsVarJ);
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }

    @Override // com.oplus.aiunit.vision.h4t
    public final h4t b(p2t p2tVar) {
        this.b = p2tVar;
        return this;
    }

    @Override // com.oplus.aiunit.vision.h4t
    public final h4t c(zzrc zzrcVar) {
        this.a.f(zzrcVar);
        return this;
    }

    @Override // com.oplus.aiunit.vision.h4t
    public final int zza() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.h4t
    public final String zzd() {
        r2t r2tVarG = this.a.j().g();
        return (r2tVarG == null || nsq.b(r2tVarG.k())) ? "NA" : (String) ise.l(r2tVarG.k());
    }
}
