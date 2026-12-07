package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/q4h;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/sm5;", "state", "", "c", "(Lcom/oplus/aiunit/vision/sm5;)Z", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class q4h {

    @NotNull
    public static final q4h a = new q4h();

    public final boolean a(@NotNull sm5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getRequireOverlayBeforePresent()) {
            return state.getOverlayPresentReady();
        }
        return true;
    }

    public final boolean b(@NotNull sm5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!state.getRequireRingBeforePresent()) {
            return true;
        }
        RingPreviewParams ringPreviewParams = state.getRingPreviewParams();
        if (ringPreviewParams != null && ringPreviewParams.j() && state.getViewWidthPx() > 0 && state.getViewHeightPx() > 0) {
            int contentWidthPx = state.getContentWidthPx();
            int contentHeightPx = state.getContentHeightPx();
            if (contentWidthPx > 0 && contentHeightPx > 0) {
                return contentWidthPx < state.getViewWidthPx() || contentHeightPx < state.getViewHeightPx();
            }
        }
        return false;
    }

    public final boolean c(@NotNull sm5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.getRequireColdStartCompositeBeforePresent() && !state.getColdStartCompositeReady()) {
            return true;
        }
        if (state.getRequireOverlayBeforePresent() && !state.getOverlayPresentReady()) {
            return true;
        }
        if (state.getRequireRingBeforePresent()) {
            return !b(state);
        }
        return false;
    }

    public final boolean d(@NotNull sm5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return c(state) && state.getColdStartDeferStaticOverlays();
    }
}
