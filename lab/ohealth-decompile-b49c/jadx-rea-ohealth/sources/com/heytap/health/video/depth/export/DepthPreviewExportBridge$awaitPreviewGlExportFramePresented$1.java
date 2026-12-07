package com.heytap.health.video.depth.export;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.video.depth.export.DepthPreviewExportBridge", f = "DepthPreviewExportBridge.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {408, 437}, m = "awaitPreviewGlExportFramePresented", n = {"targetMs", "frameIntervalMs", "frameIndex", "validateStagePosition", "timeoutMs", "deadline", "pending", "presented", "overlaysAtTarget", "overlaysFresh", "maskReady", "targetMs", "frameIntervalMs", "frameIndex", "validateStagePosition", "slackMs", "overshootMs", "minPosMs", "maxPosMs", "timeoutMs", "deadline", "posInRange"}, s = {"J$0", "J$1", "I$0", "Z$0", "J$2", "J$3", "Z$1", "Z$2", "Z$3", "Z$4", "Z$5", "J$0", "J$1", "I$0", "Z$0", "J$2", "J$3", "J$4", "J$5", "J$6", "J$7", "I$1"})
/* loaded from: classes10.dex */
public final class DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    long J$4;
    long J$5;
    long J$6;
    long J$7;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    boolean Z$3;
    boolean Z$4;
    boolean Z$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DepthPreviewExportBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1(DepthPreviewExportBridge depthPreviewExportBridge, Continuation<? super DepthPreviewExportBridge$awaitPreviewGlExportFramePresented$1> continuation) {
        super(continuation);
        this.this$0 = depthPreviewExportBridge;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.i(0L, 0L, 0, false, this);
    }
}
