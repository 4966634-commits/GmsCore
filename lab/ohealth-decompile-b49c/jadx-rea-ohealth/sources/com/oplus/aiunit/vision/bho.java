package com.oplus.aiunit.vision;

import android.net.Uri;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.model.VideoEditorMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\rJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/bho;", "", "Lcom/oplus/aiunit/vision/cho;", "spec", "", "L0", "(Lcom/oplus/aiunit/vision/cho;)V", "Lcom/oplus/aiunit/vision/dpe;", "Lcom/oplus/aiunit/vision/cpe;", "listener", "F0", "(Lcom/oplus/aiunit/vision/dpe;Lcom/oplus/aiunit/vision/cpe;)V", UserInfo.SEX_OTHER, "()V", "release", "Lcom/oplus/aiunit/vision/zho;", "j0", "()Lcom/oplus/aiunit/vision/zho;", "Lcom/oplus/aiunit/vision/sre;", "B0", "()Lcom/oplus/aiunit/vision/sre;", "Landroid/net/Uri;", "h0", "()Landroid/net/Uri;", "L", "Lcom/heytap/health/video/model/VideoEditorMode;", "getMode", "()Lcom/heytap/health/video/model/VideoEditorMode;", "mode", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface bho {
    @Nullable
    sre B0();

    void F0(@NotNull PlaybackSpec spec, @NotNull cpe listener);

    @Nullable
    default Uri L() {
        return h0();
    }

    void L0(@NotNull VideoEditorSpec spec);

    default void O() {
    }

    @NotNull
    VideoEditorMode getMode();

    @Nullable
    default Uri h0() {
        return null;
    }

    @Nullable
    zho j0();

    void release();
}
