package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/b94;", "", "<init>", "()V", "", "isCourseRequest", "hasReturnIntent", "exerciseActive", "", "currentSportMode", "requestedSportMode", "b", "(ZZZLjava/lang/Integer;I)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b94 {

    @NotNull
    public static final b94 a = new b94();

    public final boolean a(boolean isCourseRequest, boolean hasReturnIntent, boolean exerciseActive, @Nullable Integer currentSportMode, int requestedSportMode) {
        return b(isCourseRequest, hasReturnIntent, exerciseActive, currentSportMode, requestedSportMode);
    }

    public final boolean b(boolean isCourseRequest, boolean hasReturnIntent, boolean exerciseActive, @Nullable Integer currentSportMode, int requestedSportMode) {
        return isCourseRequest && hasReturnIntent && exerciseActive && (currentSportMode == null || currentSportMode.intValue() == requestedSportMode);
    }
}
