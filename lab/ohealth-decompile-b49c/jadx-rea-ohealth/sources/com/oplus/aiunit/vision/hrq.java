package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.google.android.gms.internal.measurement.zzft$zzd;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class hrq {
    public final ugr a;
    public krr b;
    public jjq c;
    public final iiq d;

    public hrq() {
        this(new ugr());
    }

    public final jjq a() {
        return this.c;
    }

    public final void b(com.google.android.gms.internal.measurement.l1 l1Var) throws com.google.android.gms.internal.measurement.zzc {
        gnq gnqVar;
        try {
            this.b = this.a.b.d();
            if (this.a.a(this.b, (zzft$zzd[]) l1Var.G().toArray(new zzft$zzd[0])) instanceof nmq) {
                throw new IllegalStateException("Program loading failed");
            }
            for (com.google.android.gms.internal.measurement.k1 k1Var : l1Var.E().G()) {
                List<zzft$zzd> listG = k1Var.G();
                String strF = k1Var.F();
                Iterator<zzft$zzd> it = listG.iterator();
                while (it.hasNext()) {
                    ioq ioqVarA = this.a.a(this.b, it.next());
                    if (!(ioqVarA instanceof coq)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    krr krrVar = this.b;
                    if (krrVar.g(strF)) {
                        ioq ioqVarC = krrVar.c(strF);
                        if (!(ioqVarC instanceof gnq)) {
                            throw new IllegalStateException("Invalid function name: " + strF);
                        }
                        gnqVar = (gnq) ioqVarC;
                    } else {
                        gnqVar = null;
                    }
                    if (gnqVar == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strF);
                    }
                    gnqVar.c(this.b, Collections.singletonList(ioqVarA));
                }
            }
        } catch (Throwable th) {
            throw new com.google.android.gms.internal.measurement.zzc(th);
        }
    }

    public final void c(String str, Callable<? extends gnq> callable) {
        this.a.b(str, callable);
    }

    public final boolean d(vjq vjqVar) throws com.google.android.gms.internal.measurement.zzc {
        try {
            this.c.b(vjqVar);
            this.a.c.h("runtime.counter", new dmq(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE)));
            this.d.b(this.b.d(), this.c);
            if (g()) {
                return true;
            }
            return f();
        } catch (Throwable th) {
            throw new com.google.android.gms.internal.measurement.zzc(th);
        }
    }

    public final /* synthetic */ gnq e() throws Exception {
        return new w3t(this.d);
    }

    public final boolean f() {
        return !this.c.f().isEmpty();
    }

    public final boolean g() {
        return !this.c.d().equals(this.c.a());
    }

    public hrq(ugr ugrVar) {
        this.a = ugrVar;
        this.b = ugrVar.b.d();
        this.c = new jjq();
        this.d = new iiq();
        ugrVar.b("internal.registerCallback", new Callable() { // from class: com.oplus.aiunit.vision.ugq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.e();
            }
        });
        ugrVar.b("internal.eventLogger", new Callable() { // from class: com.oplus.aiunit.vision.k4r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new n7s(this.i.c);
            }
        });
    }
}
