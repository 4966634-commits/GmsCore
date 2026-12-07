package com.heytap.health.video.depth.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.export.DepthPreviewExportBridge", f = "DepthPreviewExportBridge.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {342}, m = "seekOverlayVideosForExport", n = {"overlays", "durationsMs", "overlay", "player", "targetMs", "markSeekStale", "groupDurationMs", "useGroupSync", "durationMs", "overlayMs"}, s = {"L$0", "L$1", "L$3", "L$4", "J$0", "Z$0", "J$1", "I$0", "J$2", "J$3"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge$seekOverlayVideosForExport$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewExportBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewExportBridge$seekOverlayVideosForExport$1(DepthPreviewExportBridge depthPreviewExportBridge, Continuation<? super DepthPreviewExportBridge$seekOverlayVideosForExport$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewExportBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.D(0L, false, this);
    }
}
