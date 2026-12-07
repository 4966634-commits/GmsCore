package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/t0k;", "", "<init>", "()V", "", "exerciseActive", "terminalLatched", "", "externalSessionId", "localSessionId", "persistedSessionId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZJJJ)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class t0k {

    @NotNull
    public static final t0k a = new t0k();

    public final boolean a(boolean exerciseActive, boolean terminalLatched, long externalSessionId, long localSessionId, long persistedSessionId) {
        if (!exerciseActive || terminalLatched || externalSessionId == 0) {
            return false;
        }
        return externalSessionId == localSessionId || externalSessionId == persistedSessionId;
    }
}
