package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/a0p;", "", "<init>", "()V", "", "isCourseProjection", "Lcom/oplus/aiunit/vision/o3p;", "data", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZLcom/oplus/aiunit/vision/o3p;)Z", "", "b", "(Lcom/oplus/aiunit/vision/o3p;)Ljava/lang/String;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a0p {

    @NotNull
    public static final a0p a = new a0p();

    public final boolean a(boolean isCourseProjection, @NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return !isCourseProjection && data.getIsFatBurnMode();
    }

    @NotNull
    public final String b(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return (data.getIsWatchConnected() && data.getShowFatGrams() && !Intrinsics.areEqual(data.getFatGrams(), "0")) ? data.getFatGrams() : "--";
    }
}
