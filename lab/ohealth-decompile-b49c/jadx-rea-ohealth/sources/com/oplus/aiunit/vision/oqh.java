package com.oplus.aiunit.vision;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* loaded from: classes9.dex */
public final class oqh implements yd7<SchedulerConfig> {
    public final v2f<aa3> a;

    public oqh(v2f<aa3> v2fVar) {
        this.a = v2fVar;
    }

    public static SchedulerConfig a(aa3 aa3Var) {
        return (SchedulerConfig) hse.c(nqh.a(aa3Var), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static oqh b(v2f<aa3> v2fVar) {
        return new oqh(v2fVar);
    }

    @Override // com.oplus.aiunit.vision.v2f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public SchedulerConfig get() {
        return a(this.a.get());
    }
}
