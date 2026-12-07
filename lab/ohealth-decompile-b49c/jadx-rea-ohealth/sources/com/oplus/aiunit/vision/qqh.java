package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* loaded from: classes9.dex */
public final class qqh implements yd7<fvp> {
    public final v2f<Context> a;
    public final v2f<o07> b;
    public final v2f<SchedulerConfig> c;
    public final v2f<aa3> d;

    public qqh(v2f<Context> v2fVar, v2f<o07> v2fVar2, v2f<SchedulerConfig> v2fVar3, v2f<aa3> v2fVar4) {
        this.a = v2fVar;
        this.b = v2fVar2;
        this.c = v2fVar3;
        this.d = v2fVar4;
    }

    public static qqh a(v2f<Context> v2fVar, v2f<o07> v2fVar2, v2f<SchedulerConfig> v2fVar3, v2f<aa3> v2fVar4) {
        return new qqh(v2fVar, v2fVar2, v2fVar3, v2fVar4);
    }

    public static fvp c(Context context, o07 o07Var, SchedulerConfig schedulerConfig, aa3 aa3Var) {
        return (fvp) hse.c(pqh.a(context, o07Var, schedulerConfig, aa3Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fvp get() {
        return c(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
