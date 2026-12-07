package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;

/* loaded from: classes3.dex */
public abstract class zzjtc implements j4f {
    static final int zza = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());
    public static final /* synthetic */ int zzb = 0;

    public static int zzaT() {
        return zza;
    }

    @Override // com.oplus.aiunit.vision.j4f
    public final void subscribe(itl itlVar) {
        if (itlVar instanceof zzjtf) {
            zzb((zzjtf) itlVar);
        } else {
            zzjuv.zza(itlVar, "s is null");
            zzb(new zzjwm(itlVar));
        }
    }

    public final void zzb(zzjtf zzjtfVar) {
        zzjuv.zza(zzjtfVar, "s is null");
        try {
            zzjwz.zzb(this, zzjtfVar);
            zzjuv.zza(zzjtfVar, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            zzc(zzjtfVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            zzjtp.zza(th);
            zzjwz.zza(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void zzc(itl itlVar);
}
