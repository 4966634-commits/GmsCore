package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.model.SeekMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u000f\u0010\u0013\u001a\u00020\fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H&¢\u0006\u0004\b\u0015\u0010\n¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/zho;", "", "Lcom/oplus/aiunit/vision/dpe;", "spec", "Lcom/oplus/aiunit/vision/cpe;", "listener", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/dpe;Lcom/oplus/aiunit/vision/cpe;)V", "play", "()V", "pause", "", "positionMs", "Lcom/heytap/health/video/model/SeekMode;", "mode", "q", "(JLcom/heytap/health/video/model/SeekMode;)V", "g", "getCurrentPositionMs", "()J", "release", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface zho {
    static /* synthetic */ void h(zho zhoVar, long j, SeekMode seekMode, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: seekTo");
        }
        if ((i & 2) != 0) {
            seekMode = SeekMode.PRECISE;
        }
        zhoVar.q(j, seekMode);
    }

    default void g() {
    }

    long getCurrentPositionMs();

    void i(@NotNull PlaybackSpec spec, @NotNull cpe listener);

    void pause();

    void play();

    void q(long positionMs, @NotNull SeekMode mode);

    void release();
}
