package com.heytap.sports.cast.manager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.RecordingStateSnapshot;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "pendingIntentSessionId", "persistedSessionId", "", "persistedTerminal", "Lcom/oplus/aiunit/vision/xmg;", "queriedState", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJZLcom/oplus/aiunit/vision/xmg;)Z", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class s {
    public static final boolean a(long j, long j2, boolean z, @Nullable RecordingStateSnapshot recordingStateSnapshot) {
        return CastSessionToken.INSTANCE.b(j) && !z && j2 == j && recordingStateSnapshot != null && recordingStateSnapshot.getIsRecording() && recordingStateSnapshot.getSessionId() == j;
    }
}
