package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/m25;", "", "<init>", "()V", "", "sessionId", "batchSeq", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JLjava/lang/Long;)J", "", "b", "(JLjava/lang/Long;)V", "", "Ljava/util/Map;", "lastSuccessfulGpsSeqBySession", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class m25 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, Long> lastSuccessfulGpsSeqBySession = new LinkedHashMap();

    public final long a(long sessionId, @Nullable Long batchSeq) {
        if (batchSeq != null) {
            return batchSeq.longValue();
        }
        Long l = this.lastSuccessfulGpsSeqBySession.get(Long.valueOf(sessionId));
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void b(long sessionId, @Nullable Long batchSeq) {
        if (batchSeq == null) {
            return;
        }
        Map<Long, Long> map = this.lastSuccessfulGpsSeqBySession;
        Long lValueOf = Long.valueOf(sessionId);
        Long l = this.lastSuccessfulGpsSeqBySession.get(Long.valueOf(sessionId));
        map.put(lValueOf, Long.valueOf(Math.max(l != null ? l.longValue() : 0L, batchSeq.longValue())));
    }
}
