package com.heytap.sports.cast.watch.course;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.course.CourseProjectionSessionStore;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/cast/watch/course/b;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "sessionState", "", "runtimeAvailable", "Lcom/heytap/sports/cast/watch/course/CourseProjectionTransportStopAction;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;Z)Lcom/heytap/sports/cast/watch/course/CourseProjectionTransportStopAction;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final b a = new b();

    @NotNull
    public final CourseProjectionTransportStopAction a(@Nullable CourseProjectionSessionStore.State sessionState, boolean runtimeAvailable) {
        return (sessionState == CourseProjectionSessionStore.State.ACTIVE && runtimeAvailable) ? CourseProjectionTransportStopAction.STOP_LOCAL_DISPLAY : CourseProjectionTransportStopAction.REJECT;
    }
}
