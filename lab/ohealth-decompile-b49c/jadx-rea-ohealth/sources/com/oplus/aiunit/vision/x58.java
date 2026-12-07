package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/x58;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "", "fps", "", "b", "(Ljava/lang/Integer;)V", "", "Ljava/lang/Long;", "invalidateGap", "J", "lastInvalidateTime", "c", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class x58 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Long invalidateGap;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastInvalidateTime;

    public final boolean a() {
        if (this.invalidateGap == null) {
            return true;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Long l = this.invalidateGap;
        boolean z = false;
        if (l != null) {
            z = jElapsedRealtimeNanos - this.lastInvalidateTime >= l.longValue();
        }
        if (z) {
            this.lastInvalidateTime = jElapsedRealtimeNanos;
        }
        return z;
    }

    public final void b(@Nullable Integer fps) {
        if (fps == null || fps.intValue() <= 0) {
            this.invalidateGap = null;
            Log.d("FpsControl", "invalidateGap null");
            return;
        }
        Long lValueOf = Long.valueOf(960000000 / fps.intValue());
        this.invalidateGap = lValueOf;
        Log.d("FpsControl", "fps:" + fps + ", invalidateGap:" + lValueOf);
    }
}
