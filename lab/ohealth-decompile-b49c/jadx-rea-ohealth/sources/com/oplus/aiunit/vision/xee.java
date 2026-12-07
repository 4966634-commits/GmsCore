package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.phone.PhoneFloatWindowCleanupDecision;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/xee;", "", "<init>", "()V", "", "removalAttempted", "removalSucceeded", "isAttachedAfterAttempt", "Lcom/heytap/sports/cast/phone/PhoneFloatWindowCleanupDecision;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZZ)Lcom/heytap/sports/cast/phone/PhoneFloatWindowCleanupDecision;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xee {

    @NotNull
    public static final xee a = new xee();

    @NotNull
    public final PhoneFloatWindowCleanupDecision a(boolean removalAttempted, boolean removalSucceeded, boolean isAttachedAfterAttempt) {
        return isAttachedAfterAttempt ? PhoneFloatWindowCleanupDecision.RETAIN_ATTACHED_RESOURCES : PhoneFloatWindowCleanupDecision.RELEASE_RESOURCES;
    }
}
