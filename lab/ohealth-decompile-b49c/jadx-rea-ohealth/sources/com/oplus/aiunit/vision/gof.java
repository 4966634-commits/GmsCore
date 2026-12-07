package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/gof;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/lof;", "countdown", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/lof;)Ljava/lang/Long;", "", "Ljava/util/Set;", "consumedTokens", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class gof {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Set<Long> consumedTokens = new LinkedHashSet();

    @Nullable
    public final Long a(@NotNull RealtimeCountdownUi countdown) {
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        if (countdown.getConsumeOnCompletion() && this.consumedTokens.add(Long.valueOf(countdown.getToken()))) {
            return Long.valueOf(countdown.getToken());
        }
        return null;
    }
}
