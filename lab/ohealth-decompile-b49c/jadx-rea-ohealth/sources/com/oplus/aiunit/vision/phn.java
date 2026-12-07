package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\u0003J\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u0014\u0010\fJ%\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/phn;", "", "<init>", "()V", "", "c", "()Z", "", "d", "", "", "b", "()Ljava/util/List;", "", "stepGoal", "", "statStep50Time", "statStep100Time", "f", "(IJJ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "stat50Time", "stat100Time", "e", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class phn {

    @NotNull
    public static final phn a = new phn();

    @NotNull
    public final List<String> a() {
        String strU = hnh.m("home_timeline_sp").u("stat_calorie_" + nei.c(bm.a().getSsoid()), "");
        Intrinsics.checkNotNull(strU);
        return StringsKt.split$default((CharSequence) strU, new String[]{"_"}, false, 0, 6, (Object) null);
    }

    @NotNull
    public final List<String> b() {
        String strU = hnh.m("home_timeline_sp").u("stat_step_" + nei.c(bm.a().getSsoid()), "");
        Intrinsics.checkNotNull(strU);
        return StringsKt.split$default((CharSequence) strU, new String[]{"_"}, false, 0, 6, (Object) null);
    }

    public final boolean c() {
        return hnh.m("home_timeline_sp").h("in_timeline", false);
    }

    public final void d() {
        hnh.m("home_timeline_sp").D("in_timeline", true);
    }

    public final void e(int stepGoal, long stat50Time, long stat100Time) {
        hnh.m("home_timeline_sp").B("stat_calorie_" + nei.c(bm.a().getSsoid()), stepGoal + "_" + stat50Time + "_" + stat100Time);
    }

    public final void f(int stepGoal, long statStep50Time, long statStep100Time) {
        hnh.m("home_timeline_sp").B("stat_step_" + nei.c(bm.a().getSsoid()), stepGoal + "_" + statStep50Time + "_" + statStep100Time);
    }
}
