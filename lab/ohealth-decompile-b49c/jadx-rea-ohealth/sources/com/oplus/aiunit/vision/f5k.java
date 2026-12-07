package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.SportCastEndState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/f5k;", "", "<init>", "()V", "Lcom/heytap/sports/cast/manager/SportCastEndState;", "endState", "", "recordId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/manager/SportCastEndState;Ljava/lang/String;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class f5k {

    @NotNull
    public static final f5k a = new f5k();

    public final boolean a(@NotNull SportCastEndState endState, @Nullable String recordId) {
        Intrinsics.checkNotNullParameter(endState, "endState");
        if (recordId == null || StringsKt.isBlank(recordId)) {
            return false;
        }
        return endState == SportCastEndState.RECORD_READY || endState == SportCastEndState.RECORD_READY_NORMAL;
    }
}
