package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ-\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/i4l;", "", "<init>", "()V", "", "gotNewFrameDuringHold", "committedDeferred", "holdExitTimedOut", "b", "(ZZZ)Z", "transitionFrameSignaled", "hadDeferred", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZZZ)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class i4l {

    @NotNull
    public static final i4l a = new i4l();

    public final boolean a(boolean holdExitTimedOut, boolean transitionFrameSignaled, boolean gotNewFrameDuringHold, boolean hadDeferred) {
        if (transitionFrameSignaled || gotNewFrameDuringHold) {
            return true;
        }
        if (holdExitTimedOut) {
            return false;
        }
        return hadDeferred;
    }

    public final boolean b(boolean gotNewFrameDuringHold, boolean committedDeferred, boolean holdExitTimedOut) {
        return committedDeferred || gotNewFrameDuringHold || !holdExitTimedOut;
    }
}
