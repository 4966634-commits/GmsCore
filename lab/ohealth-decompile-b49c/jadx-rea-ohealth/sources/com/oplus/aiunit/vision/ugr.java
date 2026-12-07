package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.zzft$zzd;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class ugr {
    public final ssq a;
    public final krr b;
    public final krr c;
    public final jcs d;

    public ugr() {
        ssq ssqVar = new ssq();
        this.a = ssqVar;
        krr krrVar = new krr(null, ssqVar);
        this.c = krrVar;
        this.b = krrVar.d();
        jcs jcsVar = new jcs();
        this.d = jcsVar;
        krrVar.h("require", new i7t(jcsVar));
        jcsVar.b("internal.platform", new Callable() { // from class: com.oplus.aiunit.vision.u9r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new k6t();
            }
        });
        krrVar.h("runtime.counter", new dmq(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)));
    }

    public final ioq a(krr krrVar, zzft$zzd... zzft_zzdArr) {
        ioq ioqVarA = ioq.P;
        for (zzft$zzd zzft_zzd : zzft_zzdArr) {
            ioqVarA = com.google.android.gms.internal.measurement.t1.a(zzft_zzd);
            hlr.b(this.c);
            if ((ioqVarA instanceof epq) || (ioqVarA instanceof poq)) {
                ioqVarA = this.a.a(krrVar, ioqVarA);
            }
        }
        return ioqVarA;
    }

    public final void b(String str, Callable<? extends gnq> callable) {
        this.d.b(str, callable);
    }
}
