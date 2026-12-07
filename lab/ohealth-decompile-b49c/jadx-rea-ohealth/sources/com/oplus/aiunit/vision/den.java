package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\bR$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\bR*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00068\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/den;", "", "", "auto", "<init>", "(Z)V", "", "b", "()J", "c", "d", "<set-?>", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "startTime", "getDuration", "setDuration", "(J)V", "duration", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public class den {

    /* renamed from: a, reason: from kotlin metadata */
    public volatile long startTime;

    /* renamed from: b, reason: from kotlin metadata */
    public volatile long duration;

    public den(boolean z) {
        if (z) {
            b();
        }
    }

    /* renamed from: a, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final synchronized long b() {
        this.duration = 0L;
        this.startTime = System.currentTimeMillis();
        return this.startTime;
    }

    public final synchronized long c() {
        long jCurrentTimeMillis;
        jCurrentTimeMillis = System.currentTimeMillis();
        this.duration = jCurrentTimeMillis - this.startTime;
        return jCurrentTimeMillis;
    }

    public final long d() {
        c();
        return this.duration;
    }
}
