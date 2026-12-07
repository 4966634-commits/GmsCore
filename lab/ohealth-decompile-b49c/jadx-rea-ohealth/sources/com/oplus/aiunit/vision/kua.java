package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/kua;", "", "<init>", "()V", "", "lightExercise", "", "b", "(Ljava/lang/Long;)Z", "hasHistoricalLightExercise", "c", "(Z)Z", "d", "()Z", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class kua {

    @NotNull
    public static final kua a = new kua();

    @JvmStatic
    public static final boolean b(@Nullable Long lightExercise) {
        if (lightExercise == null || lightExercise.longValue() <= 0) {
            return d();
        }
        return true;
    }

    @JvmStatic
    public static final boolean c(boolean hasHistoricalLightExercise) {
        return hasHistoricalLightExercise || d();
    }

    @JvmStatic
    public static final boolean d() {
        return ((Boolean) ur5.d(lo4.managerApi.getActiveNodeId()).a(new Function1() { // from class: com.oplus.aiunit.vision.jua
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(kua.e((uv5) obj));
            }
        })).booleanValue();
    }

    public static final boolean e(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.D8(es5.BaseDevice.a.c.c);
    }
}
