package com.oplus.aiunit.vision;

import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class nhr implements jnr {
    public static final oir b = new ghr();
    public final oir a;

    public nhr() {
        tar tarVarA = tar.a();
        zjr zjrVar = zjr.c;
        mhr mhrVar = new mhr(tarVarA, b);
        Charset charset = pdr.a;
        this.a = mhrVar;
    }

    @Override // com.oplus.aiunit.vision.jnr
    public final dnr zza(Class cls) {
        ypr yprVar = com.google.android.gms.internal.mlkit_vision_barcode_bundled.x.a;
        if (!com.google.android.gms.internal.mlkit_vision_barcode_bundled.o.class.isAssignableFrom(cls)) {
            zjr zjrVar = zjr.c;
        }
        jir jirVarZzb = this.a.zzb(cls);
        if (jirVarZzb.zzb()) {
            zjr zjrVar2 = zjr.c;
            return com.google.android.gms.internal.mlkit_vision_barcode_bundled.t.f(com.google.android.gms.internal.mlkit_vision_barcode_bundled.x.r(), v8r.a(), jirVarZzb.zza());
        }
        zjr zjrVar3 = zjr.c;
        return com.google.android.gms.internal.mlkit_vision_barcode_bundled.s.w(cls, jirVarZzb, ujr.a(), xgr.a(), com.google.android.gms.internal.mlkit_vision_barcode_bundled.x.r(), jirVarZzb.zzc() + (-1) != 1 ? v8r.a() : null, eir.a());
    }
}
